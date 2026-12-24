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

public class GetV1RevisionIdWithHtml implements RestAction<Void> {
	private final Long id;
	private @Nullable String flavor;
	private @Nullable Boolean stash;

	public static GetV1RevisionIdWithHtml create(Long id) {
		return new GetV1RevisionIdWithHtml(id);
	}

	private GetV1RevisionIdWithHtml(Long id) {
		this.id = id;
	}

	public GetV1RevisionIdWithHtml flavor(@Nullable String value) {
		this.flavor = value;
		return this;
	}

	public GetV1RevisionIdWithHtml stash(@Nullable Boolean value) {
		this.stash = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_v1_revision_id_with_html";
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
		return "/v1/revision/{id}/with_html";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
		ctx.query("flavor", flavor);
		ctx.query("stash", stash);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
