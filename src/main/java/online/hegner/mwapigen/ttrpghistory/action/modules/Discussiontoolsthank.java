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
 * Send a public thank-you notification for a comment.
 *
 * <p>Extension: Discussion tools 0.0.0
 */
public final class Discussiontoolsthank
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param commentid ID of the comment to thank.
	 */
	public static Discussiontoolsthank create(String commentid, String page) {
		if (commentid == null) {
			throw new NullPointerException("commentid is marked non-null but is null");
		}
		if (page == null) {
			throw new NullPointerException("page is marked non-null but is null");
		}
		return new Discussiontoolsthank(commentid, page);
	}

	private Discussiontoolsthank(String commentid, String page) {
		if (commentid == null) {
			throw new NullPointerException("commentid is marked non-null but is null");
		}
		if (page == null) {
			throw new NullPointerException("page is marked non-null but is null");
		}
		this.commentid = commentid;
		this.page = page;
	}

	private String commentid;
	private String page;
	@Nullable private String token;

	/** ID of the comment to thank. */
	public String getCommentid() {
		return this.commentid;
	}

	public String getPage() {
		return this.page;
	}

	public Discussiontoolsthank token(String token) {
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
		var sb = new StringBuilder().append("Discussiontoolsthank(");
		{
			var __value_commentid = commentid;
			if (__value_commentid != null) {
				sb.append("commentid").append("=").append(__value_commentid);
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
			var __value_commentid = commentid;
			if (__value_commentid != null) {
				ctx.addParameter("commentid", __value_commentid);
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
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
			c.accept(Discussiontoolsthank.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolsthank.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
