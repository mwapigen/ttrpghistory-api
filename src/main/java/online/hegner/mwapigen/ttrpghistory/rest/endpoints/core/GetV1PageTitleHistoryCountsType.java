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

public class GetV1PageTitleHistoryCountsType implements RestAction<Void> {
	private final String title;
	private final String type;
	private @Nullable Long from;
	private @Nullable Long to;

	public static GetV1PageTitleHistoryCountsType create(String title, String type) {
		return new GetV1PageTitleHistoryCountsType(title, type);
	}

	public static GetV1PageTitleHistoryCountsType create(PageTitle title, String type) {
		return new GetV1PageTitleHistoryCountsType(title.toFullTitle(), type);
	}

	private GetV1PageTitleHistoryCountsType(String title, String type) {
		this.title = title;
		this.type = type;
	}

	public GetV1PageTitleHistoryCountsType from(@Nullable Long value) {
		this.from = value;
		return this;
	}

	public GetV1PageTitleHistoryCountsType to(@Nullable Long value) {
		this.to = value;
		return this;
	}

	@Override
	public String operation() {
		return "get_v1_page_title_history_counts_type_";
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
		return "/v1/page/{title}/history/counts/{type}";
	}

	@Override
	public EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public void configure(RestRequestContext ctx) {
		ctx.path("title", title);
		ctx.path("type", type);
		ctx.query("from", from);
		ctx.query("to", to);
	}

	@Override
	public @Nullable Void decode(RestResponseContext response) {
		return null;
	}
}
