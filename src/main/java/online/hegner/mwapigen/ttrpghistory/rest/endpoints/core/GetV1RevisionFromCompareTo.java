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

public class GetV1RevisionFromCompareTo implements RestAction<Void> {
	private final Long from;
	private final Long to;

	public static GetV1RevisionFromCompareTo create(Long from, Long to) {
		return new GetV1RevisionFromCompareTo(from, to);
	}

	private GetV1RevisionFromCompareTo(Long from, Long to) {
		this.from = from;
		this.to = to;
	}

	@Override
	public String operation() {
		return "get_v1_revision_from_compare_to_";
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
		return "/v1/revision/{from}/compare/{to}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("from", from);
		ctx.path("to", to);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
