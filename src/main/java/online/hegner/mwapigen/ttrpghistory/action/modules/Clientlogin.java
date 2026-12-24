package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.UserGroup;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ClientloginMessageformat;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Log in to the wiki using the interactive flow.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Login</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiClientLogin.php">includes/Api/ApiClientLogin.php</a>
 */
public class Clientlogin
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Clientlogin create() {
		return new Clientlogin();
	}

	private Clientlogin() {}

	private @Nullable Boolean mergerequestfields;
	private @Nullable ClientloginMessageformat messageformat;
	private @Nullable Boolean preservestate;
	private @Nullable List<String> requests;
	private @Nullable String returnurl;
	private @Nullable String token;

	public Clientlogin mergerequestfields(Boolean mergerequestfields) {
		this.mergerequestfields = mergerequestfields;
		return this;
	}

	public @Nullable Boolean getMergerequestfields() {
		return this.mergerequestfields;
	}

	public Clientlogin messageformat(ClientloginMessageformat messageformat) {
		this.messageformat = messageformat;
		return this;
	}

	public @Nullable ClientloginMessageformat getMessageformat() {
		return this.messageformat;
	}

	public Clientlogin preservestate(Boolean preservestate) {
		this.preservestate = preservestate;
		return this;
	}

	public @Nullable Boolean getPreservestate() {
		return this.preservestate;
	}

	public Clientlogin requests(String requests) {
		this.requests = List.of(requests);
		return this;
	}

	public Clientlogin requests(String... requests) {
		this.requests = List.of(requests);
		return this;
	}

	public @Nullable List<String> getRequests() {
		return this.requests;
	}

	public Clientlogin returnurl(String returnurl) {
		this.returnurl = returnurl;
		return this;
	}

	public @Nullable String getReturnurl() {
		return this.returnurl;
	}

	public Clientlogin token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Clientlogin(");
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				sb.append("loginmergerequestfields")
						.append("=")
						.append(__value_mergerequestfields.toString());
				sb.append(", ");
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				sb.append("loginmessageformat")
						.append("=")
						.append(__value_messageformat.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				sb.append("loginpreservestate")
						.append("=")
						.append(__value_preservestate.toString());
				sb.append(", ");
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				sb.append("loginrequests")
						.append("=")
						.append(
								__value_requests.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				sb.append("loginreturnurl").append("=").append(__value_returnurl);
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("logintoken").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_mergerequestfields = mergerequestfields;
			if (__value_mergerequestfields != null) {
				ctx.addParameter("loginmergerequestfields", __value_mergerequestfields.toString());
			}
		}
		{
			var __value_messageformat = messageformat;
			if (__value_messageformat != null) {
				ctx.addParameter("loginmessageformat", __value_messageformat.getJsonValue());
			}
		}
		{
			var __value_preservestate = preservestate;
			if (__value_preservestate != null) {
				ctx.addParameter("loginpreservestate", __value_preservestate.toString());
			}
		}
		{
			var __value_requests = requests;
			if (__value_requests != null) {
				ctx.addParameter(
						"loginrequests",
						__value_requests.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_returnurl = returnurl;
			if (__value_returnurl != null) {
				ctx.addParameter("loginreturnurl", __value_returnurl);
			}
		}
		token = ctx.requestToken(QueryTokensType.LOGIN);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("logintoken", __value_token);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Clientlogin.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Clientlogin.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
