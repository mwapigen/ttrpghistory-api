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
import online.hegner.mwapigen.ttrpghistory.action.parameters.SmwbrowseBrowse;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * API module to support browse activities for different entity types in Semantic MediaWiki.
 *
 * <p>API documentation: <a
 * href="https://www.semantic-mediawiki.org/wiki/Help:API">https://www.semantic-mediawiki.org/wiki/Help:API</a>
 */
public class Smwbrowse implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param browse Specifies the type of browse activity
	 * @param params JSON encoded parameters containing required and optional fields and depend on
	 *	 the selected browse type
	 */
	public static Smwbrowse create(@NonNull SmwbrowseBrowse browse, @NonNull String params) {
		return new Smwbrowse(browse, params);
	}

	private Smwbrowse(@NonNull SmwbrowseBrowse browse, @NonNull String params) {
		this.browse = browse;
		this.params = params;
	}

	private SmwbrowseBrowse browse;
	private String params;

	/** Specifies the type of browse activity */
	public SmwbrowseBrowse getBrowse() {
		return this.browse;
	}

	/**
	 * JSON encoded parameters containing required and optional fields and depend on the selected
	 * browse type
	 */
	public String getParams() {
		return this.params;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Smwbrowse(");
		{
			var __value_browse = browse;
			if (__value_browse != null) {
				sb.append("browse").append("=").append(__value_browse.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_params = params;
			if (__value_params != null) {
				sb.append("params").append("=").append(__value_params);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_browse = browse;
			if (__value_browse != null) {
				ctx.addParameter("browse", __value_browse.getJsonValue());
			}
		}
		{
			var __value_params = params;
			if (__value_params != null) {
				ctx.addParameter("params", __value_params);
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
			c.accept(Smwbrowse.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Smwbrowse.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
