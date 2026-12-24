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
import online.hegner.mwapigen.ttrpghistory.rest.models.core.*;

public class PostV1Page implements RestAction<V1PageResponse> {
	private @Nullable PostV1PageRequest requestBody;

	public static PostV1Page create() {
		return new PostV1Page();
	}

	private PostV1Page() {}

	public PostV1Page body(@Nullable PostV1PageRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "post_v1_page";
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
		return "/v1/page";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.header("Accept", "application/json");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable V1PageResponse decode(RestResponseContext response) {
		return response.readJson(V1PageResponse.class);
	}
}
