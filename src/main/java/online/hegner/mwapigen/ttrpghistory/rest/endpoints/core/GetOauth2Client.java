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

public class GetOauth2Client implements RestAction<Void> {
	private @Nullable Long limit;
	private @Nullable String oauthVersion;
	private @Nullable Long offset;

	public static GetOauth2Client create() {
		return new GetOauth2Client();
	}

	private GetOauth2Client() {}

	public GetOauth2Client limit(@Nullable Long value) {
		this.limit = value;
		return this;
	}

	public GetOauth2Client oauthVersion(@Nullable String value) {
		this.oauthVersion = value;
		return this;
	}

	public GetOauth2Client offset(@Nullable Long value) {
		this.offset = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_oauth2_client";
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
		return "/oauth2/client";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("limit", limit);
		ctx.query("oauth_version", oauthVersion);
		ctx.query("offset", offset);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
