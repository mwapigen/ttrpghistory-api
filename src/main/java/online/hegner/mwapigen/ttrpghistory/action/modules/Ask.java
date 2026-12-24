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
import online.hegner.mwapigen.ttrpghistory.action.parameters.AskApi_version;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/** API module to query Semantic MediaWiki using the ask language. */
public class Ask implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param query The query string in ask-language
	 */
	public static Ask create(@NonNull String query) {
		return new Ask(query);
	}

	private Ask(@NonNull String query) {
		this.query = query;
	}

	private @Nullable AskApi_version api_version;
	private String query;

	public Ask api_version(AskApi_version api_version) {
		this.api_version = api_version;
		return this;
	}

	public @Nullable AskApi_version getApi_version() {
		return this.api_version;
	}

	/** The query string in ask-language */
	public String getQuery() {
		return this.query;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Ask(");
		{
			var __value_api_version = api_version;
			if (__value_api_version != null) {
				sb.append("api_version").append("=").append(__value_api_version.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				sb.append("query").append("=").append(__value_query);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_api_version = api_version;
			if (__value_api_version != null) {
				ctx.addParameter("api_version", __value_api_version.getJsonValue());
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				ctx.addParameter("query", __value_query);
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
			c.accept(Ask.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Ask.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
