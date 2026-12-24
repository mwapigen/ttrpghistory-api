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
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

public class GetV1SearchTitle implements RestAction<V1SearchResponse> {
	private @Nullable Long limit;
	private final String q;

	public static GetV1SearchTitle create(String q) {
		return new GetV1SearchTitle(q);
	}

	private GetV1SearchTitle(String q) {
		this.q = q;
	}

	public GetV1SearchTitle limit(@Nullable Long value) {
		this.limit = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_v1_search_title";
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
		return "/v1/search/title";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.query("limit", limit);
		ctx.query("q", q);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable V1SearchResponse decode(RestResponseContext response) {
		return response.readJson(V1SearchResponse.class);
	}
}
