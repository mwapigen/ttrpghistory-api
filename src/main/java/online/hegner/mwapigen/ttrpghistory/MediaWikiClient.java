package online.hegner.mwapigen.ttrpghistory;

import java.io.Closeable;
import java.io.IOException;
import org.apache.hc.client5.http.impl.classic.CloseableHttpClient;
import online.hegner.mwapigen.ttrpghistory.action.ActionClient;
import online.hegner.mwapigen.ttrpghistory.action.ActionExecutor;
import online.hegner.mwapigen.ttrpghistory.common.HttpTransport;
import online.hegner.mwapigen.ttrpghistory.common.Retry;
import online.hegner.mwapigen.ttrpghistory.common.RetryStrategy;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageCache;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageIdResolver;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import online.hegner.mwapigen.ttrpghistory.rest.RestClient;
import online.hegner.mwapigen.ttrpghistory.rest.RestExecutor;
import org.jspecify.annotations.Nullable;

/** Shared high-level MediaWiki client facade combining the Action and REST APIs. */
public class MediaWikiClient implements Closeable, PageIdResolver {
	private static final org.slf4j.Logger log =
			org.slf4j.LoggerFactory.getLogger(MediaWikiClient.class);
	private final Site site;
	private final HttpTransport transport;
	private final ActionExecutor actionExecutor;
	private final ActionClient action;
	private final RestClient rest;

	/** Creates a client with its own default HTTP connection pool. */
	public MediaWikiClient(Site site, String oauthToken) {
		this(
				site,
				new HttpTransport(
						site, oauthToken, HttpTransport.defaultClient(), true, Retry.DEFAULT),
				new PageCache());
	}

	/** Creates a client with a custom retry strategy. */
	public MediaWikiClient(Site site, String oauthToken, RetryStrategy retryStrategy) {
		this(
				site,
				new HttpTransport(
						site, oauthToken, HttpTransport.defaultClient(), true, retryStrategy),
				new PageCache());
	}

	/** Creates a client with a custom page cache. */
	public MediaWikiClient(Site site, String oauthToken, PageCache pageCache) {
		this(
				site,
				new HttpTransport(
						site, oauthToken, HttpTransport.defaultClient(), true, Retry.DEFAULT),
				pageCache);
	}

	/**
	 * Uses a caller-supplied HTTP client, e.g. one configured with custom timeouts, proxy or pool
	 * settings. The supplied client is not closed by {@link #close()}.
	 */
	public MediaWikiClient(Site site, String oauthToken, CloseableHttpClient client) {
		this(site, oauthToken, client, false);
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied client (use this when
	 *	 the client is owned by this object)
	 */
	public MediaWikiClient(
			Site site, String oauthToken, CloseableHttpClient client, boolean closeClient) {
		this(
				site,
				new HttpTransport(site, oauthToken, client, closeClient, Retry.DEFAULT),
				new PageCache());
	}

	/**
	 * @param closeClient whether {@link #close()} should close the supplied client
	 * @param retryStrategy retry policy used for API requests
	 * @param pageCache cache for page id/title resolution
	 */
	public MediaWikiClient(
			Site site,
			String oauthToken,
			CloseableHttpClient client,
			boolean closeClient,
			RetryStrategy retryStrategy,
			PageCache pageCache) {
		this(
				site,
				new HttpTransport(site, oauthToken, client, closeClient, retryStrategy),
				pageCache);
	}

	private MediaWikiClient(Site site, HttpTransport transport, PageCache pageCache) {
		this.site = site;
		this.transport = transport;
		this.actionExecutor = new ActionExecutor(transport, pageCache);
		this.action = new ActionClient(actionExecutor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	/** Wraps an already configured Action executor; {@link #close()} closes it too. */
	public MediaWikiClient(ActionExecutor executor) {
		this.site = executor.transport().site();
		this.transport = executor.transport();
		this.actionExecutor = executor;
		this.action = new ActionClient(executor);
		this.rest = new RestClient(new RestExecutor(transport));
	}

	/** {@inheritDoc} */
	@Override
	public void close() throws IOException {
		actionExecutor.close();
	}

	/** Returns the shared HTTP transport. */
	public HttpTransport transport() {
		return transport;
	}

	/** Action API facade. */
	public ActionClient action() {
		return action;
	}

	/** REST API facade. */
	public RestClient rest() {
		return rest;
	}

	/** {@inheritDoc} */
	@Override
	@Nullable
	public PageId resolvePageId(@Nullable PageTitle title) {
		return actionExecutor.resolvePageId(title);
	}

	/** {@inheritDoc} */
	@Override
	@Nullable
	public PageTitle resolveTitle(@Nullable PageId pageid) {
		return actionExecutor.resolveTitle(pageid);
	}

	/** {@inheritDoc} */
	@Override
	public void cache(PageTitle title, PageId id) {
		actionExecutor.cache(title, id);
	}

	public Site getSite() {
		return this.site;
	}
}
