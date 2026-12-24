package online.hegner.mwapigen.ttrpghistory.rest.endpoints.core;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.EnumSet;
import org.apache.hc.core5.http.Method;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.rest.RestAction;
import online.hegner.mwapigen.ttrpghistory.rest.RestRequestContext;
import online.hegner.mwapigen.ttrpghistory.rest.RestResponseContext;

public class GetOauth2Authorize implements RestAction<Void> {
	private @Nullable String approvalCancel;
	private @Nullable String approvalPass;
	private final String clientId;
	private @Nullable String codeChallenge;
	private @Nullable String codeChallengeMethod;
	private @Nullable String redirectUri;
	private final String responseType;
	private @Nullable String scope;
	private @Nullable String state;

	public static GetOauth2Authorize create(String clientId, String responseType) {
		return new GetOauth2Authorize(clientId, responseType);
	}

	private GetOauth2Authorize(String clientId, String responseType) {
		this.clientId = clientId;
		this.responseType = responseType;
	}

	public GetOauth2Authorize approvalCancel(@Nullable String value) {
		this.approvalCancel = value;
		return this;
	}

	public GetOauth2Authorize approvalPass(@Nullable String value) {
		this.approvalPass = value;
		return this;
	}

	public GetOauth2Authorize codeChallenge(@Nullable String value) {
		this.codeChallenge = value;
		return this;
	}

	public GetOauth2Authorize codeChallengeMethod(@Nullable String value) {
		this.codeChallengeMethod = value;
		return this;
	}

	public GetOauth2Authorize redirectUri(@Nullable String value) {
		this.redirectUri = value;
		return this;
	}

	public GetOauth2Authorize scope(@Nullable String value) {
		this.scope = value;
		return this;
	}

	public GetOauth2Authorize state(@Nullable String value) {
		this.state = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_oauth2_authorize";
	}

	@Override
	public Method method() {
		return Method.GET;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/oauth2/authorize";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("approval_cancel", approvalCancel);
		ctx.query("approval_pass", approvalPass);
		ctx.query("client_id", clientId);
		ctx.query("code_challenge", codeChallenge);
		ctx.query("code_challenge_method", codeChallengeMethod);
		ctx.query("redirect_uri", redirectUri);
		ctx.query("response_type", responseType);
		ctx.query("scope", scope);
		ctx.query("state", state);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
