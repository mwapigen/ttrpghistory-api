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

public class GetV1PageTitleWithHtml implements RestAction<GetV1PageTitleWithHtmlResponse> {
	private final String title;
	private @Nullable String flavor;
	private @Nullable String redirect;
	private @Nullable Boolean stash;

	public static GetV1PageTitleWithHtml create(String title) {
		return new GetV1PageTitleWithHtml(title);
	}

	public static GetV1PageTitleWithHtml create(PageTitle title) {
		return new GetV1PageTitleWithHtml(title.toFullTitle());
	}

	private GetV1PageTitleWithHtml(String title) {
		this.title = title;
	}

	public GetV1PageTitleWithHtml flavor(@Nullable String value) {
		this.flavor = value;
		return this;
	}

	public GetV1PageTitleWithHtml redirect(@Nullable String value) {
		this.redirect = value;
		return this;
	}

	public GetV1PageTitleWithHtml stash(@Nullable Boolean value) {
		this.stash = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_v1_page_title_with_html";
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
		return "/v1/page/{title}/with_html";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.query("flavor", flavor);
		ctx.query("redirect", redirect);
		ctx.query("stash", stash);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable GetV1PageTitleWithHtmlResponse decode(RestResponseContext response) {
		return response.readJson(GetV1PageTitleWithHtmlResponse.class);
	}
}
