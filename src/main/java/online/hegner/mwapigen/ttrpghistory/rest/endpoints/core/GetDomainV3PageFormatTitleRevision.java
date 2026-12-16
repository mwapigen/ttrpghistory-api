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

public class GetDomainV3PageFormatTitleRevision implements RestAction<Void> {
	private final String domain;
	private final String format;
	private final String title;
	private final String revision;

	public static GetDomainV3PageFormatTitleRevision create(
			String domain, String format, String title, String revision) {
		return new GetDomainV3PageFormatTitleRevision(domain, format, title, revision);
	}

	public static GetDomainV3PageFormatTitleRevision create(
			String domain, String format, PageTitle title, String revision) {
		return new GetDomainV3PageFormatTitleRevision(
				domain, format, title.toFullTitle(), revision);
	}

	private GetDomainV3PageFormatTitleRevision(
			String domain, String format, String title, String revision) {
		this.domain = domain;
		this.format = format;
		this.title = title;
		this.revision = revision;
	}

	@Override
	public String operation() {
		return "get_domain_v3_page_format_title_revision_";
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
		return "/{domain}/v3/page/{format}/{title}/{revision}";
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
		ctx.path("revision", revision);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
