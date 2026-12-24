package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.UserGroup;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryCirrusbuilddocBuilders;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryProp.QueryPropModule;

/** Dump of a CirrusSearch article document from the database servers */
public class QueryCirrusbuilddoc implements Module<ApiResponse>, QueryPropModule<ApiResponse> {
	public static QueryCirrusbuilddoc create() {
		return new QueryCirrusbuilddoc();
	}

	private QueryCirrusbuilddoc() {}

	private @Nullable List<QueryCirrusbuilddocBuilders> builders;
	private @Nullable String limiterprofile;

	/** Type of data to extract */
	public QueryCirrusbuilddoc builders(QueryCirrusbuilddocBuilders builders) {
		this.builders = List.of(builders);
		return this;
	}

	/** Type of data to extract */
	public QueryCirrusbuilddoc builders(QueryCirrusbuilddocBuilders... builders) {
		this.builders = List.of(builders);
		return this;
	}

	/** Type of data to extract */
	public @Nullable List<QueryCirrusbuilddocBuilders> getBuilders() {
		return this.builders;
	}

	/** Profile to use when limiting the size of the document */
	public QueryCirrusbuilddoc limiterprofile(String limiterprofile) {
		this.limiterprofile = limiterprofile;
		return this;
	}

	/** Profile to use when limiting the size of the document */
	public @Nullable String getLimiterprofile() {
		return this.limiterprofile;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		long count = 0L;
		var pages = response.path("pages");
		for (var page : pages) {
			var value = page.path("cirrusbuilddoc");
			if (value.isMissingNode() || value.isNull()) continue;
			count += value.isArray() ? value.size() : 1L;
		}
		return count;
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryCirrusbuilddoc(");
		{
			var __value_builders = builders;
			if (__value_builders != null) {
				sb.append("cbbuilders")
						.append("=")
						.append(
								__value_builders.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_limiterprofile = limiterprofile;
			if (__value_limiterprofile != null) {
				sb.append("cblimiterprofile").append("=").append(__value_limiterprofile);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_builders = builders;
			if (__value_builders != null) {
				ctx.addParameter(
						"cbbuilders",
						__value_builders.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_limiterprofile = limiterprofile;
			if (__value_limiterprofile != null) {
				ctx.addParameter("cblimiterprofile", __value_limiterprofile);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(QueryCirrusbuilddoc.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryCirrusbuilddoc.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
