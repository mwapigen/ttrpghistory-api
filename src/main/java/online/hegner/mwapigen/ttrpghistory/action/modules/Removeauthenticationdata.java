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
 * Remove authentication data for the current user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Manage_authentication_data">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Manage_authentication_data</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiRemoveAuthenticationData.php">includes/Api/ApiRemoveAuthenticationData.php</a>
 */
public final class Removeauthenticationdata
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Removeauthenticationdata create(String request) {
		if (request == null) {
			throw new NullPointerException("request is marked non-null but is null");
		}
		return new Removeauthenticationdata(request);
	}

	private Removeauthenticationdata(String request) {
		if (request == null) {
			throw new NullPointerException("request is marked non-null but is null");
		}
		this.request = request;
	}

	private String request;
	@Nullable private String token;

	public String getRequest() {
		return this.request;
	}

	public Removeauthenticationdata token(String token) {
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
		var sb = new StringBuilder().append("Removeauthenticationdata(");
		{
			var __value_request = request;
			if (__value_request != null) {
				sb.append("request").append("=").append(__value_request);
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
			var __value_request = request;
			if (__value_request != null) {
				ctx.addParameter("request", __value_request);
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
			c.accept(Removeauthenticationdata.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Removeauthenticationdata.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
