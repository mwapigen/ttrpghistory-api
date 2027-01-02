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
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MoveWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Move a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Move">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Move</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiMove.php">includes/Api/ApiMove.php</a>
 */
public final class Move implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param to Title to rename the page to.
	 */
	public static Move create(String to) {
		if (to == null) {
			throw new NullPointerException("to is marked non-null but is null");
		}
		return new Move(to);
	}

	private Move(String to) {
		if (to == null) {
			throw new NullPointerException("to is marked non-null but is null");
		}
		this.to = to;
	}

	@Nullable private String from;
	@Nullable private Long fromid;
	@Nullable private Boolean ignorewarnings;
	@Nullable private Boolean movesubpages;
	@Nullable private Boolean movetalk;
	@Nullable private Boolean noredirect;
	@Nullable private String reason;
	@Nullable private List<String> tags;
	private String to;
	@Nullable private String token;
	@Nullable private MoveWatchlist watchlist;

	/** Title of the page to rename. Cannot be used together with <var>fromid</var>. */
	public Move from(String from) {
		this.from = from;
		return this;
	}

	/** Title of the page to rename. Cannot be used together with <var>fromid</var>. */
	@Nullable
	public String getFrom() {
		return this.from;
	}

	/** Page ID of the page to rename. Cannot be used together with <var>from</var>. */
	public Move fromid(Long fromid) {
		this.fromid = fromid;
		return this;
	}

	/** Page ID of the page to rename. Cannot be used together with <var>from</var>. */
	@Nullable
	public Long getFromid() {
		return this.fromid;
	}

	/** Ignore any warnings. */
	public Move ignorewarnings(Boolean ignorewarnings) {
		this.ignorewarnings = ignorewarnings;
		return this;
	}

	/** Ignore any warnings. */
	@Nullable
	public Boolean getIgnorewarnings() {
		return this.ignorewarnings;
	}

	/** Rename subpages, if applicable. */
	public Move movesubpages(Boolean movesubpages) {
		this.movesubpages = movesubpages;
		return this;
	}

	/** Rename subpages, if applicable. */
	@Nullable
	public Boolean getMovesubpages() {
		return this.movesubpages;
	}

	/** Rename the talk page, if it exists. */
	public Move movetalk(Boolean movetalk) {
		this.movetalk = movetalk;
		return this;
	}

	/** Rename the talk page, if it exists. */
	@Nullable
	public Boolean getMovetalk() {
		return this.movetalk;
	}

	/** Don't create a redirect. */
	public Move noredirect(Boolean noredirect) {
		this.noredirect = noredirect;
		return this;
	}

	/** Don't create a redirect. */
	@Nullable
	public Boolean getNoredirect() {
		return this.noredirect;
	}

	/** Reason for the rename. */
	public Move reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the rename. */
	@Nullable
	public String getReason() {
		return this.reason;
	}

	/**
	 * Change tags to apply to the entry in the move log and to the null revision on the destination
	 * page.
	 */
	public Move tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/**
	 * Change tags to apply to the entry in the move log and to the null revision on the destination
	 * page.
	 */
	public Move tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/**
	 * Change tags to apply to the entry in the move log and to the null revision on the destination
	 * page.
	 */
	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	/** Title to rename the page to. */
	public String getTo() {
		return this.to;
	}

	public Move token(String token) {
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
	public Move watchlist(MoveWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	@Nullable
	public MoveWatchlist getWatchlist() {
		return this.watchlist;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Move(");
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("from").append("=").append(__value_from);
				sb.append(", ");
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				sb.append("fromid").append("=").append(__value_fromid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				sb.append("ignorewarnings").append("=").append(__value_ignorewarnings.toString());
				sb.append(", ");
			}
		}
		{
			var __value_movesubpages = movesubpages;
			if (__value_movesubpages != null) {
				sb.append("movesubpages").append("=").append(__value_movesubpages.toString());
				sb.append(", ");
			}
		}
		{
			var __value_movetalk = movetalk;
			if (__value_movetalk != null) {
				sb.append("movetalk").append("=").append(__value_movetalk.toString());
				sb.append(", ");
			}
		}
		{
			var __value_noredirect = noredirect;
			if (__value_noredirect != null) {
				sb.append("noredirect").append("=").append(__value_noredirect.toString());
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
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to);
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
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("from", __value_from);
			}
		}
		{
			var __value_fromid = fromid;
			if (__value_fromid != null) {
				ctx.addParameter("fromid", __value_fromid.toString());
			}
		}
		{
			var __value_ignorewarnings = ignorewarnings;
			if (__value_ignorewarnings != null) {
				ctx.addParameter("ignorewarnings", __value_ignorewarnings.toString());
			}
		}
		{
			var __value_movesubpages = movesubpages;
			if (__value_movesubpages != null) {
				ctx.addParameter("movesubpages", __value_movesubpages.toString());
			}
		}
		{
			var __value_movetalk = movetalk;
			if (__value_movetalk != null) {
				ctx.addParameter("movetalk", __value_movetalk.toString());
			}
		}
		{
			var __value_noredirect = noredirect;
			if (__value_noredirect != null) {
				ctx.addParameter("noredirect", __value_noredirect.toString());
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
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to);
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
			c.accept(Move.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Move.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
