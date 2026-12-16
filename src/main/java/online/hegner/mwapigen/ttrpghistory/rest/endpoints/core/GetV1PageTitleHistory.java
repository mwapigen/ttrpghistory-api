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

public class GetV1PageTitleHistory implements RestAction<GetV1PageTitleHistoryResponse> {
	private final String title;
	private @Nullable String filter;
	private @Nullable Long newerThan;
	private @Nullable Long olderThan;

	public static GetV1PageTitleHistory create(String title) {
		return new GetV1PageTitleHistory(title);
	}

	public static GetV1PageTitleHistory create(PageTitle title) {
		return new GetV1PageTitleHistory(title.toFullTitle());
	}

	private GetV1PageTitleHistory(String title) {
		this.title = title;
	}

	public GetV1PageTitleHistory filter(@Nullable String value) {
		this.filter = value;
		return this;
	}

	public GetV1PageTitleHistory newerThan(@Nullable Long value) {
		this.newerThan = value;
		return this;
	}

	public GetV1PageTitleHistory olderThan(@Nullable Long value) {
		this.olderThan = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_v1_page_title_history";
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
		return "/v1/page/{title}/history";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.query("filter", filter);
		ctx.query("newer_than", newerThan);
		ctx.query("older_than", olderThan);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetV1PageTitleHistoryResponse decode(RestResponseContext response) {
		return response.readJson(GetV1PageTitleHistoryResponse.class);
	}
}
