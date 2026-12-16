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
import online.hegner.mwapigen.ttrpghistory.rest.models.core.*;

public class GetV1FileTitle implements RestAction<GetV1FileTitleResponse> {
	private final String title;

	public static GetV1FileTitle create(String title) {
		return new GetV1FileTitle(title);
	}

	public static GetV1FileTitle create(PageTitle title) {
		return new GetV1FileTitle(title.toFullTitle());
	}

	private GetV1FileTitle(String title) {
		this.title = title;
	}

	@Override
	public String operation() {
		return "get_v1_file_title_";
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
		return "/v1/file/{title}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetV1FileTitleResponse decode(RestResponseContext response) {
		return response.readJson(GetV1FileTitleResponse.class);
	}
}
