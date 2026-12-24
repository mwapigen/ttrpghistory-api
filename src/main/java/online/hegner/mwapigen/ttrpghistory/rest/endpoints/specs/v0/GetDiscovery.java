package online.hegner.mwapigen.ttrpghistory.rest.endpoints.specs.v0;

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

public class GetDiscovery implements RestAction<Void> {
	public static GetDiscovery create() {
		return new GetDiscovery();
	}

	private GetDiscovery() {}

	@Override
	public String operation() {
		return "get_discovery";
	}

	@Override
	public Method method() {
		return Method.GET;
	}

	@Override
	public String base() {
		return "/specs/v0";
	}

	@Override
	public String pathTemplate() {
		return "/discovery";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
