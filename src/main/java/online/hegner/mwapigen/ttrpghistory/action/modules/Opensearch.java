package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.OpensearchFormat;
import online.hegner.mwapigen.ttrpghistory.action.parameters.OpensearchRedirects;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Search the wiki using the OpenSearch protocol.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Opensearch">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Opensearch</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiOpenSearch.php">includes/Api/ApiOpenSearch.php</a>
 */
public final class Opensearch implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param search Search string.
	 */
	public static Opensearch create(String search) {
		if (search == null) {
			throw new NullPointerException("search is marked non-null but is null");
		}
		return new Opensearch(search);
	}

	private Opensearch(String search) {
		if (search == null) {
			throw new NullPointerException("search is marked non-null but is null");
		}
		this.search = search;
	}

	@Nullable private OpensearchFormat format;
	@Nullable private Integer limit;
	@Nullable private List<NS> namespace;
	@Nullable private OpensearchRedirects redirects;
	private String search;
	@Nullable private Boolean warningsaserror;

	/** The format of the output. */
	public Opensearch format(OpensearchFormat format) {
		this.format = format;
		return this;
	}

	/** The format of the output. */
	@Nullable
	public OpensearchFormat getFormat() {
		return this.format;
	}

	/** Maximum number of results to return. */
	public Opensearch limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** Maximum number of results to return. */
	@Nullable
	public Integer getLimit() {
		return this.limit;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	public Opensearch namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	public Opensearch namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Namespaces to search. Ignored if <var>search</var> begins with a valid namespace prefix. */
	@Nullable
	public List<NS> getNamespace() {
		return this.namespace;
	}

	/** How to handle redirects: */
	public Opensearch redirects(OpensearchRedirects redirects) {
		this.redirects = redirects;
		return this;
	}

	/** How to handle redirects: */
	@Nullable
	public OpensearchRedirects getRedirects() {
		return this.redirects;
	}

	/** Search string. */
	public String getSearch() {
		return this.search;
	}

	/**
	 * If warnings are raised with <kbd>format=json</kbd>, return an API error instead of ignoring
	 * them.
	 */
	public Opensearch warningsaserror(Boolean warningsaserror) {
		this.warningsaserror = warningsaserror;
		return this;
	}

	/**
	 * If warnings are raised with <kbd>format=json</kbd>, return an API error instead of ignoring
	 * them.
	 */
	@Nullable
	public Boolean getWarningsaserror() {
		return this.warningsaserror;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Opensearch(");
		{
			var __value_format = format;
			if (__value_format != null) {
				sb.append("format").append("=").append(__value_format.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				sb.append("search").append("=").append(__value_search);
				sb.append(", ");
			}
		}
		{
			var __value_warningsaserror = warningsaserror;
			if (__value_warningsaserror != null) {
				sb.append("warningsaserror").append("=").append(__value_warningsaserror.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_format = format;
			if (__value_format != null) {
				ctx.addParameter("format", __value_format.getJsonValue());
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("limit", __value_limit.toString());
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"namespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.getJsonValue());
			}
		}
		{
			var __value_search = search;
			if (__value_search != null) {
				ctx.addParameter("search", __value_search);
			}
		}
		{
			var __value_warningsaserror = warningsaserror;
			if (__value_warningsaserror != null) {
				ctx.addParameter("warningsaserror", __value_warningsaserror.toString());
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
			c.accept(Opensearch.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Opensearch.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
