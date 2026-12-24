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
import online.hegner.mwapigen.ttrpghistory.rest.models.core.*;

public class PostOauth2ClientClientKeyResetSecret implements RestAction<Void> {
	private final String clientKey;
	private @Nullable PostOauth2ClientClientKeyResetSecretRequest requestBody;

	public static PostOauth2ClientClientKeyResetSecret create(String clientKey) {
		return new PostOauth2ClientClientKeyResetSecret(clientKey);
	}

	private PostOauth2ClientClientKeyResetSecret(String clientKey) {
		this.clientKey = clientKey;
	}

	public PostOauth2ClientClientKeyResetSecret body(
			@Nullable PostOauth2ClientClientKeyResetSecretRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "post_oauth2_client_client_key_reset_secret";
	}

	@Override
	public Method method() {
		return Method.POST;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/oauth2/client/{client_key}/reset_secret";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("client_key", clientKey);
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
