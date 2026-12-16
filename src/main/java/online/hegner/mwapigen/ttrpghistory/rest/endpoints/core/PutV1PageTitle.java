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
import online.hegner.mwapigen.ttrpghistory.common.PageTitle;
import online.hegner.mwapigen.ttrpghistory.rest.RestAction;
import online.hegner.mwapigen.ttrpghistory.rest.RestRequestContext;
import online.hegner.mwapigen.ttrpghistory.rest.RestResponseContext;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;
import online.hegner.mwapigen.ttrpghistory.rest.models.core.*;

public class PutV1PageTitle implements RestAction<V1PageResponse> {
	private final String title;
	private @Nullable PutV1PageTitleRequest requestBody;

	public static PutV1PageTitle create(String title) {
		return new PutV1PageTitle(title);
	}

	public static PutV1PageTitle create(PageTitle title) {
		return new PutV1PageTitle(title.toFullTitle());
	}

	private PutV1PageTitle(String title) {
		this.title = title;
	}

	public PutV1PageTitle body(@Nullable PutV1PageTitleRequest value) {
		this.requestBody = value;
		return this;
	}

	@Override
	public String operation() {
		return "put_v1_page_title_";
	}

	@Override
	public Method method() {
		return Method.PUT;
	}

	@Override
	public String base() {
		return "";
	}

	@Override
	public String pathTemplate() {
		return "/v1/page/{title}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.header("Accept", "application/json");
		if (requestBody == null) throw new IllegalArgumentException("Request body is required");
		if (requestBody != null) ctx.jsonBody(requestBody);
	}

	@Override
	public @Nullable V1PageResponse decode(RestResponseContext response) {
		return response.readJson(V1PageResponse.class);
	}
}
