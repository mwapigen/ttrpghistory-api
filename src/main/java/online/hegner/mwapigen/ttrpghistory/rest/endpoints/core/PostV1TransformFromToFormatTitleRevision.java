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

public class PostV1TransformFromToFormatTitleRevision implements RestAction<Void> {
	private final String from;
	private final String format;
	private final String title;
	private final String revision;

	public static PostV1TransformFromToFormatTitleRevision create(
			String from, String format, String title, String revision) {
		return new PostV1TransformFromToFormatTitleRevision(from, format, title, revision);
	}

	public static PostV1TransformFromToFormatTitleRevision create(
			String from, String format, PageTitle title, String revision) {
		return new PostV1TransformFromToFormatTitleRevision(
				from, format, title.toFullTitle(), revision);
	}

	private PostV1TransformFromToFormatTitleRevision(
			String from, String format, String title, String revision) {
		this.from = from;
		this.format = format;
		this.title = title;
		this.revision = revision;
	}

	@Override
	public String operation() {
		return "post_v1_transform_from_to_format_title_revision_";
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
		return "/v1/transform/{from}/to/{format}/{title}/{revision}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("from", from);
		ctx.path("format", format);
		ctx.path("title", title);
		ctx.path("revision", revision);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
