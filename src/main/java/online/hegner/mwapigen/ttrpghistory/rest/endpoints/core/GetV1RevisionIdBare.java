package online.hegner.mwapigen.ttrpghistory.rest.endpoints.core;

import java.util.EnumSet;
import org.apache.hc.core5.http.Method;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.rest.RestAction;
import online.hegner.mwapigen.ttrpghistory.rest.RestRequestContext;
import online.hegner.mwapigen.ttrpghistory.rest.RestResponseContext;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

public class GetV1RevisionIdBare implements RestAction<V1RevisionIdResponse> {
	private final Long id;

	public static GetV1RevisionIdBare create(Long id) {
		return new GetV1RevisionIdBare(id);
	}

	private GetV1RevisionIdBare(Long id) {
		this.id = id;
	}

	@Override
	public String operation() {
		return "get_v1_revision_id_bare";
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
		return "/v1/revision/{id}/bare";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("id", id);
		ctx.header("Accept", "application/json");
	}

	@Override
	public @Nullable V1RevisionIdResponse decode(RestResponseContext response) {
		return response.readJson(V1RevisionIdResponse.class);
	}
}
