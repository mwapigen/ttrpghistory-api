package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.time.Instant;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.action.responses.EditResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.EditContentformat;
import online.hegner.mwapigen.ttrpghistory.action.parameters.EditContentmodel;
import online.hegner.mwapigen.ttrpghistory.action.parameters.EditWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Create and edit pages.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Edit">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Edit</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiEditPage.php">includes/Api/ApiEditPage.php</a>
 */
public final class Edit
		implements Module<EditResponse>, TokenModule, MainActionModule<EditResponse> {
	/**
	 * @param title Title of the page to edit. Cannot be used together with <var>pageid</var>.
	 */
	public static Edit create(MWRef title) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		return new Edit(title);
	}

	private Edit(MWRef title) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		this.title = title;
	}

	@Nullable private String appendtext;
	@Nullable private Long baserevid;
	@Nullable private Instant basetimestamp;
	@Nullable private Boolean bot;
	@Nullable private EditContentformat contentformat;
	@Nullable private EditContentmodel contentmodel;
	@Nullable private Boolean createonly;
	@Nullable private String md5;
	@Nullable private Boolean minor;
	@Nullable private Boolean nocreate;
	@Nullable private Boolean notminor;
	@Nullable private String prependtext;
	@Nullable private Boolean recreate;
	@Nullable private Boolean redirect;
	@Nullable private String returnto;
	@Nullable private String returntoanchor;
	@Nullable private String returntoquery;
	@Nullable private String section;
	@Nullable private String sectiontitle;
	@Nullable private Instant starttimestamp;
	@Nullable private String summary;
	@Nullable private List<String> tags;
	@Nullable private String text;
	@Nullable private String token;
	@Nullable private Long undo;
	@Nullable private Long undoafter;
	@Nullable private EditWatchlist watchlist;
	private MWRef title;

	/**
	 * Add this text to the end of the page or section. Overrides text.
	 *
	 * <p>Use section=new to append a new section, rather than this parameter.
	 */
	public Edit appendtext(String appendtext) {
		this.appendtext = appendtext;
		return this;
	}

	/**
	 * Add this text to the end of the page or section. Overrides text.
	 *
	 * <p>Use section=new to append a new section, rather than this parameter.
	 */
	@Nullable
	public String getAppendtext() {
		return this.appendtext;
	}

	/**
	 * ID of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions]]. Self-conflicts cause the
	 * edit to fail unless basetimestamp is set.
	 */
	public Edit baserevid(Long baserevid) {
		this.baserevid = baserevid;
		return this;
	}

	/**
	 * ID of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions]]. Self-conflicts cause the
	 * edit to fail unless basetimestamp is set.
	 */
	@Nullable
	public Long getBaserevid() {
		return this.baserevid;
	}

	/**
	 * Timestamp of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions&rvprop=timestamp]].
	 * Self-conflicts are ignored.
	 */
	public Edit basetimestamp(Instant basetimestamp) {
		this.basetimestamp = basetimestamp;
		return this;
	}

	/**
	 * Timestamp of the base revision, used to detect edit conflicts. May be obtained through
	 * [[Special:ApiHelp/query+revisions|action=query&prop=revisions&rvprop=timestamp]].
	 * Self-conflicts are ignored.
	 */
	@Nullable
	public Instant getBasetimestamp() {
		return this.basetimestamp;
	}

	/** Mark this edit as a bot edit. */
	public Edit bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/** Mark this edit as a bot edit. */
	@Nullable
	public Boolean getBot() {
		return this.bot;
	}

	/** Content serialization format used for the input text. */
	public Edit contentformat(EditContentformat contentformat) {
		this.contentformat = contentformat;
		return this;
	}

	/** Content serialization format used for the input text. */
	@Nullable
	public EditContentformat getContentformat() {
		return this.contentformat;
	}

	/** Content model of the new content. */
	public Edit contentmodel(EditContentmodel contentmodel) {
		this.contentmodel = contentmodel;
		return this;
	}

	/** Content model of the new content. */
	@Nullable
	public EditContentmodel getContentmodel() {
		return this.contentmodel;
	}

	/** Don't edit the page if it exists already. */
	public Edit createonly(Boolean createonly) {
		this.createonly = createonly;
		return this;
	}

	/** Don't edit the page if it exists already. */
	@Nullable
	public Boolean getCreateonly() {
		return this.createonly;
	}

	/**
	 * The MD5 hash of the text parameter, or the prependtext and appendtext parameters
	 * concatenated. If set, the edit won't be done unless the hash is correct.
	 */
	public Edit md5(String md5) {
		this.md5 = md5;
		return this;
	}

	/**
	 * The MD5 hash of the text parameter, or the prependtext and appendtext parameters
	 * concatenated. If set, the edit won't be done unless the hash is correct.
	 */
	@Nullable
	public String getMd5() {
		return this.md5;
	}

	/** Mark this edit as a minor edit. */
	public Edit minor(Boolean minor) {
		this.minor = minor;
		return this;
	}

	/** Mark this edit as a minor edit. */
	@Nullable
	public Boolean getMinor() {
		return this.minor;
	}

	/** Throw an error if the page doesn't exist. */
	public Edit nocreate(Boolean nocreate) {
		this.nocreate = nocreate;
		return this;
	}

	/** Throw an error if the page doesn't exist. */
	@Nullable
	public Boolean getNocreate() {
		return this.nocreate;
	}

	/**
	 * Do not mark this edit as a minor edit even if the "{{int:tog-minordefault}}" user preference
	 * is set.
	 */
	public Edit notminor(Boolean notminor) {
		this.notminor = notminor;
		return this;
	}

	/**
	 * Do not mark this edit as a minor edit even if the "{{int:tog-minordefault}}" user preference
	 * is set.
	 */
	@Nullable
	public Boolean getNotminor() {
		return this.notminor;
	}

	/** Add this text to the beginning of the page or section. Overrides text. */
	public Edit prependtext(String prependtext) {
		this.prependtext = prependtext;
		return this;
	}

	/** Add this text to the beginning of the page or section. Overrides text. */
	@Nullable
	public String getPrependtext() {
		return this.prependtext;
	}

	/** Override any errors about the page having been deleted in the meantime. */
	public Edit recreate(Boolean recreate) {
		this.recreate = recreate;
		return this;
	}

	/** Override any errors about the page having been deleted in the meantime. */
	@Nullable
	public Boolean getRecreate() {
		return this.recreate;
	}

	/** Automatically resolve redirects. */
	public Edit redirect(Boolean redirect) {
		this.redirect = redirect;
		return this;
	}

	/** Automatically resolve redirects. */
	@Nullable
	public Boolean getRedirect() {
		return this.redirect;
	}

	/**
	 * Page title. If saving the edit created a temporary account, the API may respond with an URL
	 * that the client should visit to complete logging in. If this parameter is provided, the URL
	 * will redirect to the given page, instead of the page that was edited.
	 */
	public Edit returnto(String returnto) {
		this.returnto = returnto;
		return this;
	}

	/**
	 * Page title. If saving the edit created a temporary account, the API may respond with an URL
	 * that the client should visit to complete logging in. If this parameter is provided, the URL
	 * will redirect to the given page, instead of the page that was edited.
	 */
	@Nullable
	public String getReturnto() {
		return this.returnto;
	}

	/**
	 * URL fragment (with leading <kbd>#</kbd>). If saving the edit created a temporary account, the
	 * API may respond with an URL that the client should visit to complete logging in. If this
	 * parameter is provided, the URL will redirect to a page with the given fragment.
	 */
	public Edit returntoanchor(String returntoanchor) {
		this.returntoanchor = returntoanchor;
		return this;
	}

	/**
	 * URL fragment (with leading <kbd>#</kbd>). If saving the edit created a temporary account, the
	 * API may respond with an URL that the client should visit to complete logging in. If this
	 * parameter is provided, the URL will redirect to a page with the given fragment.
	 */
	@Nullable
	public String getReturntoanchor() {
		return this.returntoanchor;
	}

	/**
	 * URL query parameters (with leading <kbd>?</kbd>). If saving the edit created a temporary
	 * account, the API may respond with an URL that the client should visit to complete logging in.
	 * If this parameter is provided, the URL will redirect to a page with the given query
	 * parameters.
	 */
	public Edit returntoquery(String returntoquery) {
		this.returntoquery = returntoquery;
		return this;
	}

	/**
	 * URL query parameters (with leading <kbd>?</kbd>). If saving the edit created a temporary
	 * account, the API may respond with an URL that the client should visit to complete logging in.
	 * If this parameter is provided, the URL will redirect to a page with the given query
	 * parameters.
	 */
	@Nullable
	public String getReturntoquery() {
		return this.returntoquery;
	}

	/**
	 * Section identifier. <kbd>0</kbd> for the top section, <kbd>new</kbd> for a new section. Often
	 * a positive integer, but can also be non-numeric.
	 */
	public Edit section(String section) {
		this.section = section;
		return this;
	}

	/**
	 * Section identifier. <kbd>0</kbd> for the top section, <kbd>new</kbd> for a new section. Often
	 * a positive integer, but can also be non-numeric.
	 */
	@Nullable
	public String getSection() {
		return this.section;
	}

	/** The title for a new section when using <var>section=new</var>. */
	public Edit sectiontitle(String sectiontitle) {
		this.sectiontitle = sectiontitle;
		return this;
	}

	/** The title for a new section when using <var>section=new</var>. */
	@Nullable
	public String getSectiontitle() {
		return this.sectiontitle;
	}

	/**
	 * Timestamp when the editing process began, used to detect edit conflicts. An appropriate value
	 * may be obtained using <var>[[Special:ApiHelp/main|curtimestamp]]</var> when beginning the
	 * edit process (e.g. when loading the page content to edit).
	 */
	public Edit starttimestamp(Instant starttimestamp) {
		this.starttimestamp = starttimestamp;
		return this;
	}

	/**
	 * Timestamp when the editing process began, used to detect edit conflicts. An appropriate value
	 * may be obtained using <var>[[Special:ApiHelp/main|curtimestamp]]</var> when beginning the
	 * edit process (e.g. when loading the page content to edit).
	 */
	@Nullable
	public Instant getStarttimestamp() {
		return this.starttimestamp;
	}

	/**
	 * Edit summary.
	 *
	 * <p>When this parameter is not provided or empty, [[mw:Special:MyLanguage/Autosummary|an edit
	 * summary may be generated automatically]].
	 *
	 * <p>When using <var>section=new</var> and <var>sectiontitle</var> is not provided, the value
	 * of this parameter is used for the section title instead, and an edit summary is generated
	 * automatically.
	 */
	public Edit summary(String summary) {
		this.summary = summary;
		return this;
	}

	/**
	 * Edit summary.
	 *
	 * <p>When this parameter is not provided or empty, [[mw:Special:MyLanguage/Autosummary|an edit
	 * summary may be generated automatically]].
	 *
	 * <p>When using <var>section=new</var> and <var>sectiontitle</var> is not provided, the value
	 * of this parameter is used for the section title instead, and an edit summary is generated
	 * automatically.
	 */
	@Nullable
	public String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the revision. */
	public Edit tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	public Edit tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the revision. */
	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	/** Page content. */
	public Edit text(String text) {
		this.text = text;
		return this;
	}

	/** Page content. */
	@Nullable
	public String getText() {
		return this.text;
	}

	/**
	 * The token should always be sent as the last parameter, or at least after the text parameter.
	 */
	public Edit token(String token) {
		this.token = token;
		return this;
	}

	/**
	 * The token should always be sent as the last parameter, or at least after the text parameter.
	 */
	@Nullable
	public String getToken() {
		return this.token;
	}

	/** Undo this revision. Overrides text, prependtext and appendtext. */
	public Edit undo(Long undo) {
		this.undo = undo;
		return this;
	}

	/** Undo this revision. Overrides text, prependtext and appendtext. */
	@Nullable
	public Long getUndo() {
		return this.undo;
	}

	/** Undo all revisions from undo to this one. If not set, just undo one revision. */
	public Edit undoafter(Long undoafter) {
		this.undoafter = undoafter;
		return this;
	}

	/** Undo all revisions from undo to this one. If not set, just undo one revision. */
	@Nullable
	public Long getUndoafter() {
		return this.undoafter;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Edit watchlist(EditWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	@Nullable
	public EditWatchlist getWatchlist() {
		return this.watchlist;
	}

	public MWRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public Class<EditResponse> responseType() {
		return EditResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Edit(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_appendtext = appendtext;
			if (__value_appendtext != null) {
				sb.append("appendtext").append("=").append(__value_appendtext);
				sb.append(", ");
			}
		}
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				sb.append("baserevid").append("=").append(__value_baserevid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_basetimestamp = basetimestamp;
			if (__value_basetimestamp != null) {
				sb.append("basetimestamp")
						.append("=")
						.append(
								__value_basetimestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				sb.append("contentformat").append("=").append(__value_contentformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				sb.append("contentmodel").append("=").append(__value_contentmodel.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_createonly = createonly;
			if (__value_createonly != null) {
				sb.append("createonly").append("=").append(__value_createonly.toString());
				sb.append(", ");
			}
		}
		{
			var __value_md5 = md5;
			if (__value_md5 != null) {
				sb.append("md5").append("=").append(__value_md5);
				sb.append(", ");
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				sb.append("minor").append("=").append(__value_minor.toString());
				sb.append(", ");
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				sb.append("nocreate").append("=").append(__value_nocreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_notminor = notminor;
			if (__value_notminor != null) {
				sb.append("notminor").append("=").append(__value_notminor.toString());
				sb.append(", ");
			}
		}
		{
			var __value_prependtext = prependtext;
			if (__value_prependtext != null) {
				sb.append("prependtext").append("=").append(__value_prependtext);
				sb.append(", ");
			}
		}
		{
			var __value_recreate = recreate;
			if (__value_recreate != null) {
				sb.append("recreate").append("=").append(__value_recreate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				sb.append("redirect").append("=").append(__value_redirect.toString());
				sb.append(", ");
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				sb.append("returnto").append("=").append(__value_returnto);
				sb.append(", ");
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				sb.append("returntoanchor").append("=").append(__value_returntoanchor);
				sb.append(", ");
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				sb.append("returntoquery").append("=").append(__value_returntoquery);
				sb.append(", ");
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				sb.append("section").append("=").append(__value_section);
				sb.append(", ");
			}
		}
		{
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				sb.append("sectiontitle").append("=").append(__value_sectiontitle);
				sb.append(", ");
			}
		}
		{
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				sb.append("starttimestamp")
						.append("=")
						.append(
								__value_starttimestamp
										.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
										.toString());
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				sb.append("text").append("=").append(__value_text);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		{
			var __value_undo = undo;
			if (__value_undo != null) {
				sb.append("undo").append("=").append(__value_undo.toString());
				sb.append(", ");
			}
		}
		{
			var __value_undoafter = undoafter;
			if (__value_undoafter != null) {
				sb.append("undoafter").append("=").append(__value_undoafter.toString());
				sb.append(", ");
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				sb.append("watchlist").append("=").append(__value_watchlist.getJsonValue());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __page_title = title;
			if (__page_title != null) {
				var ref = __page_title;
				if (ref instanceof PageId pageId) {
					ctx.addParameter("pageid", pageId.getId());
				} else {
					ctx.addParameter("title", ref.toMWTitle(ctx.api()).toFullTitle());
				}
			}
		}
		{
			var __value_appendtext = appendtext;
			if (__value_appendtext != null) {
				ctx.addParameter("appendtext", __value_appendtext);
			}
		}
		{
			var __value_baserevid = baserevid;
			if (__value_baserevid != null) {
				ctx.addParameter("baserevid", __value_baserevid.toString());
			}
		}
		{
			var __value_basetimestamp = basetimestamp;
			if (__value_basetimestamp != null) {
				ctx.addParameter(
						"basetimestamp",
						__value_basetimestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
			}
		}
		{
			var __value_contentformat = contentformat;
			if (__value_contentformat != null) {
				ctx.addParameter("contentformat", __value_contentformat.getJsonValue());
			}
		}
		{
			var __value_contentmodel = contentmodel;
			if (__value_contentmodel != null) {
				ctx.addParameter("contentmodel", __value_contentmodel.getJsonValue());
			}
		}
		{
			var __value_createonly = createonly;
			if (__value_createonly != null) {
				ctx.addParameter("createonly", __value_createonly.toString());
			}
		}
		{
			var __value_md5 = md5;
			if (__value_md5 != null) {
				ctx.addParameter("md5", __value_md5);
			}
		}
		{
			var __value_minor = minor;
			if (__value_minor != null) {
				ctx.addParameter("minor", __value_minor.toString());
			}
		}
		{
			var __value_nocreate = nocreate;
			if (__value_nocreate != null) {
				ctx.addParameter("nocreate", __value_nocreate.toString());
			}
		}
		{
			var __value_notminor = notminor;
			if (__value_notminor != null) {
				ctx.addParameter("notminor", __value_notminor.toString());
			}
		}
		{
			var __value_prependtext = prependtext;
			if (__value_prependtext != null) {
				ctx.addParameter("prependtext", __value_prependtext);
			}
		}
		{
			var __value_recreate = recreate;
			if (__value_recreate != null) {
				ctx.addParameter("recreate", __value_recreate.toString());
			}
		}
		{
			var __value_redirect = redirect;
			if (__value_redirect != null) {
				ctx.addParameter("redirect", __value_redirect.toString());
			}
		}
		{
			var __value_returnto = returnto;
			if (__value_returnto != null) {
				ctx.addParameter("returnto", __value_returnto);
			}
		}
		{
			var __value_returntoanchor = returntoanchor;
			if (__value_returntoanchor != null) {
				ctx.addParameter("returntoanchor", __value_returntoanchor);
			}
		}
		{
			var __value_returntoquery = returntoquery;
			if (__value_returntoquery != null) {
				ctx.addParameter("returntoquery", __value_returntoquery);
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("section", __value_section);
			}
		}
		{
			var __value_sectiontitle = sectiontitle;
			if (__value_sectiontitle != null) {
				ctx.addParameter("sectiontitle", __value_sectiontitle);
			}
		}
		{
			var __value_starttimestamp = starttimestamp;
			if (__value_starttimestamp != null) {
				ctx.addParameter(
						"starttimestamp",
						__value_starttimestamp
								.truncatedTo(java.time.temporal.ChronoUnit.SECONDS)
								.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_text = text;
			if (__value_text != null) {
				ctx.addParameter("text", __value_text);
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_undo = undo;
			if (__value_undo != null) {
				ctx.addParameter("undo", __value_undo.toString());
			}
		}
		{
			var __value_undoafter = undoafter;
			if (__value_undoafter != null) {
				ctx.addParameter("undoafter", __value_undoafter.toString());
			}
		}
		{
			var __value_watchlist = watchlist;
			if (__value_watchlist != null) {
				ctx.addParameter("watchlist", __value_watchlist.getJsonValue());
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Module.Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Edit.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Edit.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
