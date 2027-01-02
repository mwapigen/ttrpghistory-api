package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.responses.SmwbrowseResponse;
import online.hegner.mwapigen.ttrpghistory.action.parameters.SmwbrowseBrowse;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * API module to support browse activities for different entity types in Semantic MediaWiki.
 *
 * <p>Extension: Semantic MediaWiki 7.4.1
 *
 * <p>API documentation: <a
 * href="https://www.semantic-mediawiki.org/wiki/Help:API">https://www.semantic-mediawiki.org/wiki/Help:API</a>
 */
public final class Smwbrowse
		implements Module<SmwbrowseResponse>, MainActionModule<SmwbrowseResponse> {
	/**
	 * @param browse Specifies the type of browse activity
	 * @param params JSON encoded parameters containing required and optional fields and depend on
	 *	 the selected browse type
	 */
	public static Smwbrowse create(SmwbrowseBrowse browse, String params) {
		if (browse == null) {
			throw new NullPointerException("browse is marked non-null but is null");
		}
		if (params == null) {
			throw new NullPointerException("params is marked non-null but is null");
		}
		return new Smwbrowse(browse, params);
	}

	private Smwbrowse(SmwbrowseBrowse browse, String params) {
		if (browse == null) {
			throw new NullPointerException("browse is marked non-null but is null");
		}
		if (params == null) {
			throw new NullPointerException("params is marked non-null but is null");
		}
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

	@Override
	public Class<SmwbrowseResponse> responseType() {
		return SmwbrowseResponse.class;
	}

	@Override
	public String responseKey() {
		return "query";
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
	public Module.Builder builder() {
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
