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

public class GetDomainV3PageFormatTitle implements RestAction<Void> {
	private final String domain;
	private final String format;
	private final String title;

	public static GetDomainV3PageFormatTitle create(String domain, String format, String title) {
		return new GetDomainV3PageFormatTitle(domain, format, title);
	}

	public static GetDomainV3PageFormatTitle create(String domain, String format, PageTitle title) {
		return new GetDomainV3PageFormatTitle(domain, format, title.toFullTitle());
	}

	private GetDomainV3PageFormatTitle(String domain, String format, String title) {
		this.domain = domain;
		this.format = format;
		this.title = title;
	}

	@Override
	public String operation() {
		return "get_domain_v3_page_format_title_";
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
		return "/{domain}/v3/page/{format}/{title}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("domain", domain);
		ctx.path("format", format);
		ctx.path("title", title);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
