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
import online.hegner.mwapigen.ttrpghistory.action.responses.DeleteResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.DeleteWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Delete a page.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Delete">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Delete</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiDelete.php">includes/Api/ApiDelete.php</a>
 */
public final class Delete
		implements Module<DeleteResponse>, TokenModule, MainActionModule<DeleteResponse> {
	/**
	 * @param title Title of the page to delete. Cannot be used together with <var>pageid</var>.
	 */
	public static Delete create(MWRef title) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		return new Delete(title);
	}

	private Delete(MWRef title) {
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		this.title = title;
	}

	@Nullable private Boolean deletetalk;
	@Nullable private String oldimage;
	@Nullable private String reason;
	@Nullable private List<String> tags;
	@Nullable private String token;
	@Nullable private DeleteWatchlist watchlist;
	private MWRef title;

	/** Delete the talk page, if it exists. */
	public Delete deletetalk(Boolean deletetalk) {
		this.deletetalk = deletetalk;
		return this;
	}

	/** Delete the talk page, if it exists. */
	@Nullable
	public Boolean getDeletetalk() {
		return this.deletetalk;
	}

	/**
	 * The name of the old image to delete as provided by
	 * [[Special:ApiHelp/query+imageinfo|action=query&prop=imageinfo&iiprop=archivename]].
	 */
	public Delete oldimage(String oldimage) {
		this.oldimage = oldimage;
		return this;
	}

	/**
	 * The name of the old image to delete as provided by
	 * [[Special:ApiHelp/query+imageinfo|action=query&prop=imageinfo&iiprop=archivename]].
	 */
	@Nullable
	public String getOldimage() {
		return this.oldimage;
	}

	/** Reason for the deletion. If not set, an automatically generated reason will be used. */
	public Delete reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for the deletion. If not set, an automatically generated reason will be used. */
	@Nullable
	public String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Delete tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	public Delete tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the deletion log. */
	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	public Delete token(String token) {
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
	public Delete watchlist(DeleteWatchlist watchlist) {
		this.watchlist = watchlist;
		return this;
	}

	/**
	 * Unconditionally add or remove the page from the current user's watchlist, use preferences
	 * (ignored for bot users) or do not change watch.
	 */
	@Nullable
	public DeleteWatchlist getWatchlist() {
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
	public Class<DeleteResponse> responseType() {
		return DeleteResponse.class;
	}

	public String toString() {
		var sb = new StringBuilder().append("Delete(");
		{
			var __page_title = title;
			if (__page_title != null) {
				sb.append("title=").append(__page_title).append(", ");
			}
		}
		{
			var __value_deletetalk = deletetalk;
			if (__value_deletetalk != null) {
				sb.append("deletetalk").append("=").append(__value_deletetalk.toString());
				sb.append(", ");
			}
		}
		{
			var __value_oldimage = oldimage;
			if (__value_oldimage != null) {
				sb.append("oldimage").append("=").append(__value_oldimage);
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
			var __value_deletetalk = deletetalk;
			if (__value_deletetalk != null) {
				ctx.addParameter("deletetalk", __value_deletetalk.toString());
			}
		}
		{
			var __value_oldimage = oldimage;
			if (__value_oldimage != null) {
				ctx.addParameter("oldimage", __value_oldimage);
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
			c.accept(Delete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Delete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
