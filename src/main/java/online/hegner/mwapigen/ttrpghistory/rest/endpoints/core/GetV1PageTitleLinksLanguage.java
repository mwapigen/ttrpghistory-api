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

public class GetV1PageTitleLinksLanguage
		implements RestAction<List<GetV1PageTitleLinksLanguageResponseItem>> {
	private final String title;

	public static GetV1PageTitleLinksLanguage create(String title) {
		return new GetV1PageTitleLinksLanguage(title);
	}

	public static GetV1PageTitleLinksLanguage create(PageTitle title) {
		return new GetV1PageTitleLinksLanguage(title.toFullTitle());
	}

	private GetV1PageTitleLinksLanguage(String title) {
		this.title = title;
	}

	@Override
	public String operation() {
		return "get_v1_page_title_links_language";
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
		return "/v1/page/{title}/links/language";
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
	public @Nullable List<GetV1PageTitleLinksLanguageResponseItem> decode(
			RestResponseContext response) {
		return response.readJson(
				new TypeReference<List<GetV1PageTitleLinksLanguageResponseItem>>() {});
	}
}
