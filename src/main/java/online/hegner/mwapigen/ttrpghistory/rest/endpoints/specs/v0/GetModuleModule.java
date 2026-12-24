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

public class GetModuleModule implements RestAction<Void> {
	private final String module;

	public static GetModuleModule create(String module) {
		return new GetModuleModule(module);
	}

	private GetModuleModule(String module) {
		this.module = module;
	}

	@Override
	public String operation() {
		return "get_module_module_";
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
		return "/module/{module}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("module", module);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
