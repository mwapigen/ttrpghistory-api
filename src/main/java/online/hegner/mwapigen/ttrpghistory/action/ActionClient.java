package online.hegner.mwapigen.ttrpghistory.action;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.ActionExecutor.RequestResult;
import online.hegner.mwapigen.ttrpghistory.action.modules.Edit;
import online.hegner.mwapigen.ttrpghistory.action.modules.Parse;
import online.hegner.mwapigen.ttrpghistory.action.modules.Query;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryInfo;
import online.hegner.mwapigen.ttrpghistory.action.parameters.EditContentmodel;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ParseProp;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryInfoProp;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryProp.QueryPropModule;
import online.hegner.mwapigen.ttrpghistory.action.responses.EditResponse;
import online.hegner.mwapigen.ttrpghistory.action.responses.Page;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import online.hegner.mwapigen.ttrpghistory.common.Exceptions.ApiException;
import online.hegner.mwapigen.ttrpghistory.common.RetryStrategy;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWTitle;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWTitleLike;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageCache;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JavaType;

/** High-level facade for the Action API using a shared executor. */
public class ActionClient {
	private static final org.slf4j.Logger log =
			org.slf4j.LoggerFactory.getLogger(ActionClient.class);
	private static final int DISPLAY_TITLE_BATCH_SIZE = 50;
	@Nullable private final String botname;
	private final ActionExecutor executor;

	/** Creates an Action client with its own default HTTP connection pool. */
	public ActionClient(Site site, String botname, String oauthToken) {
		this(botname, new ActionExecutor(site, oauthToken));
	}

	/** Creates an Action client. */
	public ActionClient(Site site, String botname, String oauthToken, RetryStrategy retryStrategy) {
		this(botname, new ActionExecutor(site, oauthToken, retryStrategy));
	}

	/** Creates an Action client. */
	public ActionClient(Site site, String botname, String oauthToken, PageCache pageCache) {
		this(botname, new ActionExecutor(site, oauthToken, pageCache));
	}

	/** Creates an Action client. */
	public ActionClient(Site site, String botname, String oauthToken, CloseableHttpClient client) {
		this(site, botname, oauthToken, client, false);
	}

	/** Creates an Action client. */
	public ActionClient(
			Site site,
			String botname,
			String oauthToken,
			CloseableHttpClient client,
			boolean closeClient) {
		this(botname, new ActionExecutor(site, oauthToken, client, closeClient));
	}

	/** Creates an Action client. */
	public ActionClient(
			Site site,
			String botname,
			String oauthToken,
			CloseableHttpClient client,
			boolean closeClient,
			RetryStrategy retryStrategy,
			PageCache pageCache) {
		this(
				botname,
				new ActionExecutor(
						site, oauthToken, client, closeClient, retryStrategy, pageCache));
	}

	/** Wraps an already configured Action executor without a bot-name prefix. */
	public ActionClient(ActionExecutor executor) {
		this.botname = null;
		this.executor = executor;
	}

	/** Wraps an already configured Action executor with a bot-name summary prefix. */
	public ActionClient(String botname, ActionExecutor executor) {
		this.botname = botname;
		this.executor = executor;
	}

	/** Fetches the raw wikitext of a page. */
	@Nullable
	public String getWikitext(MWRef page) throws ApiException {
		var q = Parse.create().prop(ParseProp.WIKITEXT).page(page);
		var response = executor.run(q);
		return response == null ? null : response.getWikitext();
	}

	/** Checks whether a page exists. */
	public boolean exists(MWRef page) throws ApiException {
		if (page instanceof PageId) return true;
		var q = Query.create().titles(page);
		var resp = executor.run(q);
		if (resp == null) return false;
		var pages = resp.getPages();
		if (pages == null || pages.isEmpty()) return false;
		return !Boolean.TRUE.equals(pages.getFirst().getMissing());
	}

	/** Queries page properties for a page. */
	public Page getPageProperties(MWRef page, QueryPropModule<?>... props) throws ApiException {
		var q = Query.create().prop(props).titles(page);
		var resp = executor.run(q);
		if (resp == null) throw new IllegalStateException("Query returned no pages");
		var pages = resp.getPages();
		if (pages == null || pages.isEmpty())
			throw new IllegalStateException("Query returned no pages");
		return pages.getFirst();
	}

	/**
	 * Returns the display title for a page, or null when the page is missing. Results are cached
	 * per page on the executor's {@link PageCache}.
	 */
	@Nullable
	public String getDisplayTitle(MWTitleLike page) throws ApiException {
		Objects.requireNonNull(page, "page");
		return getDisplayTitles(List.of(page)).get(page);
	}

	/**
	 * Returns the display titles for multiple pages, keyed by the supplied titles. Missing pages
	 * map to null. Results are cached per page on the executor's {@link PageCache}, so repeated
	 * calls do not issue requests for already known pages.
	 */
	public Map<MWTitleLike, @Nullable String> getDisplayTitles(MWTitleLike... pages)
			throws ApiException {
		Objects.requireNonNull(pages, "pages");
		return getDisplayTitles(List.of(pages));
	}

	/**
	 * Returns the display titles for multiple pages, keyed by the supplied titles. Missing pages
	 * map to null. Results are cached per page on the executor's {@link PageCache}, so repeated
	 * calls do not issue requests for already known pages.
	 */
	public Map<MWTitleLike, @Nullable String> getDisplayTitles(
			Iterable<? extends MWTitleLike> pages) throws ApiException {
		Objects.requireNonNull(pages, "pages");
		var result = new LinkedHashMap<MWTitleLike, @Nullable String>();
		for (var page : pages) {
			Objects.requireNonNull(page, "page");
			result.putIfAbsent(page, null);
		}
		if (result.isEmpty()) return result;
		var cache = executor.pageCache();
		var unresolved = new LinkedHashSet<PageTitle>();
		for (var page : result.keySet()) {
			var title = normalizeTitle(page);
			if (cache.hasDisplayTitle(title)) result.put(page, cache.getDisplayTitle(title));
			else unresolved.add(title);
		}
		fetchDisplayTitles(unresolved);
		for (var page : result.keySet())
			result.put(page, cache.getDisplayTitle(normalizeTitle(page)));
		return result;
	}

	private void fetchDisplayTitles(Iterable<PageTitle> titles) throws ApiException {
		var batch = new ArrayList<PageTitle>();
		for (var title : titles) {
			batch.add(title);
			if (batch.size() >= DISPLAY_TITLE_BATCH_SIZE) {
				fetchDisplayTitleBatch(batch);
				batch.clear();
			}
		}
		if (!batch.isEmpty()) fetchDisplayTitleBatch(batch);
	}

	private void fetchDisplayTitleBatch(List<PageTitle> batch) throws ApiException {
		var query =
				Query.create()
						.prop(QueryInfo.create().prop(QueryInfoProp.DISPLAYTITLE))
						.titles(batch.toArray(MWRef[]::new));
		var response = executor.run(query);
		if (response != null && response.getPages() != null) {
			for (var page : response.getPages()) cachePageDisplayTitle(page);
		}
		var cache = executor.pageCache();
		for (var title : batch) {
			if (!cache.hasDisplayTitle(title)) cache.putDisplayTitle(title, null);
		}
	}

	private void cachePageDisplayTitle(Page page) {
		var ref = page.getPage();
		if (!(ref instanceof PageTitle title)) return;
		var displayTitle = Boolean.TRUE.equals(page.getMissing()) ? null : page.getDisplaytitle();
		executor.pageCache().putDisplayTitle(title, displayTitle);
	}

	private PageTitle normalizeTitle(MWTitleLike title) {
		if (title instanceof PageTitle pageTitle) return pageTitle.withoutHash();
		if (title instanceof MWTitle mwTitle)
			return PageRef.of(executor.getSite(), mwTitle.withoutHash());
		throw new IllegalArgumentException("Unsupported page title: " + title);
	}

	/** Edits a page and returns the edit response. */
	@Nullable
	public EditResponse edit(MWRef page, String content, String reason) throws ApiException {
		return edit(page, content, reason, null);
	}

	/** Edits a page and returns the edit response. */
	@Nullable
	public EditResponse edit(
			MWRef page, String content, String reason, @Nullable EditContentmodel contentModel)
			throws ApiException {
		log.info("Editing {}", page);
		var summary = botname == null || botname.isBlank() ? reason : botname + ": " + reason;
		var q = Edit.create(page).text(content).bot(true).summary(summary);
		if (contentModel != null) q.contentmodel(contentModel);
		var response = executor.run(q);
		if (response == null) throw new IllegalStateException("Edit returned no response");
		return response;
	}

	/** Runs an Action API module and returns its typed response. */
	@Nullable
	public <T extends ApiResponse> T run(Module<?> action, Class<T> type) throws ApiException {
		return executor.run(action, type);
	}

	/** Runs an Action API module and returns its typed response. */
	@Nullable
	public <RESPONSE extends ApiResponse> RESPONSE run(Module<RESPONSE> action)
			throws ApiException {
		return executor.run(action);
	}

	/** Runs a module and returns both the response envelope and a mapped result. */
	public <T> RequestResult<T> complexRun(Module<?> action, String mappedField, JavaType type)
			throws ApiException {
		return executor.complexRun(action, mappedField, type);
	}

	@Nullable
	public String getBotname() {
		return this.botname;
	}
}
