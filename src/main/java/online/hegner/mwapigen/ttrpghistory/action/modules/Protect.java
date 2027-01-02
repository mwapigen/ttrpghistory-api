package online.hegner.mwapigen.ttrpghistory.action.modules;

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
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ProtectWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Change the protection level of a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Protect">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Protect</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiProtect.php">includes/Api/ApiProtect.php</a>
 */
public final class Protect
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param title Title of the page to (un)protect. Cannot be used together with pageid.
	 * @param protections List of protection levels, formatted <kbd>action=level</kbd> (e.g.
	 *	 <kbd>edit=sysop</kbd>). A level of <kbd>all</kbd> means everyone is allowed to take the
	 *	 action, i.e. no restriction. <strong>Note:</strong> Any actions not listed will have
	 *	 restrictions removed.
	 */
	public static Protect create(MWRef title, String protections) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		if (protections == null) {
			throw new NullPointerException("protections is marked non-null but is null");
		}
		return new Protect(title, protections);
	}

	private Protect(MWRef title, String protections) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		if (protections == null) {
			throw new NullPointerException("protections is marked non-null but is null");
		}
		this.title = title;
		this.protections = List.of(protections);
	}

	@Nullable private Boolean cascade;
	@Nullable private List<String> expiry;
	private List<String> protections;
	@Nullable private String reason;
	@Nullable private List<String> tags;
	@Nullable private String token;
	@Nullable private ProtectWatchlist watchlist;
	private MWRef title;

	/**
	 * Enable cascading protection (i.e. protect transcluded templates and images used in this
	 * page). Ignored if none of the given protection levels support cascading.
	 */
	public Protect cascade(Boolean cascade) {
		this.cascade = cascade;
		return this;
	}

	/**
	 * Enable cascading protection (i.e. protect transcluded templates and images used in this
	 * page). Ignored if none of the given protection levels support cascading.
	 */
	@Nullable
	public Boolean getCascade() {
		return this.cascade;
	}

	/**
	 * Expiry timestamps. If only one timestamp is set, it'll be used for all protections. Use
	 * <kbd>infinite</kbd>, <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd>, for a
	 * never-expiring protection.
	 */
	public Protect expiry(String expiry) {
		this.expiry = List.of(expiry);
		return this;
	}

	/**
	 * Expiry timestamps. If only one timestamp is set, it'll be used for all protections. Use
	 * <kbd>infinite</kbd>, <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd>, for a
	 * never-expiring protection.
	 */
	public Protect expiry(String... expiry) {
		this.expiry = List.of(expiry);
		return this;
	}

	/**
	 * Expiry timestamps. If only one timestamp is set, it'll be used for all protections. Use
	 * <kbd>infinite</kbd>, <kbd>indefinite</kbd>, <kbd>infinity</kbd>, or <kbd>never</kbd>, for a
	 * never-expiring protection.
	 */
	@Nullable
	public List<String> getExpiry() {
		return this.expiry;
	}

	/**
	 * List of protection levels, formatted <kbd>action=level</kbd> (e.g. <kbd>edit=sysop</kbd>). A
	 * level of <kbd>all</kbd> means everyone is allowed to take the action, i.e. no restriction.
	 *
	 * <p><strong>Note:</strong> Any actions not listed will have restrictions removed.
	 */
	public List<String> getProtections() {
		return this.protections;
	}

	/** Reason for (un)protecting. */
	public Protect reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for (un)protecting. */
	@Nullable
	public String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the entry in the protection log. */
	public Protect tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the protection log. */
	public Protect tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the protection log. */
	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	public Protect token(String token) {
		this.token = token;
		return this;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	public Protect watchlist(ProtectWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	@Nullable
	public ProtectWatchlist getWatchlist() {
		return this.watchlist;
	}

	public MWRef getTitle() {
		return this.title;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Protect(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_cascade = cascade;
			if (__value_cascade != null) {
				sb.append("cascade").append("=").append(__value_cascade.toString());
				sb.append(", ");
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				sb.append("expiry")
						.append("=")
						.append(
								__value_expiry.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_protections = protections;
			if (__value_protections != null) {
				sb.append("protections")
						.append("=")
						.append(
								__value_protections.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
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
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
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
			var __value_cascade = cascade;
			if (__value_cascade != null) {
				ctx.addParameter("cascade", __value_cascade.toString());
			}
		}
		{
			var __value_expiry = expiry;
			if (__value_expiry != null) {
				ctx.addParameter(
						"expiry",
						__value_expiry.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_protections = protections;
			if (__value_protections != null) {
				ctx.addParameter(
						"protections",
						__value_protections.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Protect.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Protect.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
