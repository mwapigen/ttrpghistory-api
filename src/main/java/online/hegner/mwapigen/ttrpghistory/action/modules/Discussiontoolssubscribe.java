package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Subscribe (or unsubscribe) to receive notifications about a topic.
 *
 * <p>Extension: Discussion tools 0.0.0
 */
public final class Discussiontoolssubscribe
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param commentname Name of the topic to subscribe to (or unsubscribe from)
	 * @param page A page on which the topic appears
	 * @param subscribe True to subscribe, false to unsubscribe
	 */
	public static Discussiontoolssubscribe create(
			String commentname, String page, Boolean subscribe) {
		if (commentname == null) {
			throw new NullPointerException("commentname is marked non-null but is null");
		}
		if (page == null) {
			throw new NullPointerException("page is marked non-null but is null");
		}
		if (subscribe == null) {
			throw new NullPointerException("subscribe is marked non-null but is null");
		}
		return new Discussiontoolssubscribe(commentname, page, subscribe);
	}

	private Discussiontoolssubscribe(String commentname, String page, Boolean subscribe) {
		if (commentname == null) {
			throw new NullPointerException("commentname is marked non-null but is null");
		}
		if (page == null) {
			throw new NullPointerException("page is marked non-null but is null");
		}
		if (subscribe == null) {
			throw new NullPointerException("subscribe is marked non-null but is null");
		}
		this.commentname = commentname;
		this.page = page;
		this.subscribe = subscribe;
	}

	private String commentname;
	private String page;
	private Boolean subscribe;
	@Nullable private String token;

	/** Name of the topic to subscribe to (or unsubscribe from) */
	public String getCommentname() {
		return this.commentname;
	}

	/** A page on which the topic appears */
	public String getPage() {
		return this.page;
	}

	/** True to subscribe, false to unsubscribe */
	public Boolean getSubscribe() {
		return this.subscribe;
	}

	public Discussiontoolssubscribe token(String token) {
		this.token = token;
		return this;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Discussiontoolssubscribe(");
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				sb.append("commentname").append("=").append(__value_commentname);
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("page").append("=").append(__value_page);
				sb.append(", ");
			}
		}
		{
			var __value_subscribe = subscribe;
			if (__value_subscribe != null) {
				sb.append("subscribe").append("=").append(__value_subscribe.toString());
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				ctx.addParameter("commentname", __value_commentname);
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
			}
		}
		{
			var __value_subscribe = subscribe;
			if (__value_subscribe != null) {
				ctx.addParameter("subscribe", __value_subscribe.toString());
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
			c.accept(Discussiontoolssubscribe.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolssubscribe.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
