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
import online.hegner.mwapigen.ttrpghistory.action.parameters.AskargsApi_version;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * API module to query Semantic MediaWiki using the ask language as list of conditions, printouts
 * and parameters.
 */
public class Askargs implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param conditions The query conditions, i.e. the requirements for a subject to be included
	 */
	public static Askargs create(@NonNull String conditions) {
		return new Askargs(conditions);
	}

	private Askargs(@NonNull String conditions) {
		this.conditions = List.of(conditions);
	}

	private @Nullable AskargsApi_version api_version;
	private List<String> conditions;
	private @Nullable List<String> parameters;
	private @Nullable List<String> printouts;

	public Askargs api_version(AskargsApi_version api_version) {
		this.api_version = api_version;
		return this;
	}

	public @Nullable AskargsApi_version getApi_version() {
		return this.api_version;
	}

	/** The query conditions, i.e. the requirements for a subject to be included */
	public List<String> getConditions() {
		return this.conditions;
	}

	/** The query parameters, i.e. all non-condition and non-printout arguments */
	public Askargs parameters(String parameters) {
		this.parameters = List.of(parameters);
		return this;
	}

	/** The query parameters, i.e. all non-condition and non-printout arguments */
	public Askargs parameters(String... parameters) {
		this.parameters = List.of(parameters);
		return this;
	}

	/** The query parameters, i.e. all non-condition and non-printout arguments */
	public @Nullable List<String> getParameters() {
		return this.parameters;
	}

	/** The query printouts, i.e. the properties to show per subject */
	public Askargs printouts(String printouts) {
		this.printouts = List.of(printouts);
		return this;
	}

	/** The query printouts, i.e. the properties to show per subject */
	public Askargs printouts(String... printouts) {
		this.printouts = List.of(printouts);
		return this;
	}

	/** The query printouts, i.e. the properties to show per subject */
	public @Nullable List<String> getPrintouts() {
		return this.printouts;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Askargs(");
		{
			var __value_api_version = api_version;
			if (__value_api_version != null) {
				sb.append("api_version").append("=").append(__value_api_version.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_conditions = conditions;
			if (__value_conditions != null) {
				sb.append("conditions")
						.append("=")
						.append(
								__value_conditions.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_parameters = parameters;
			if (__value_parameters != null) {
				sb.append("parameters")
						.append("=")
						.append(
								__value_parameters.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_printouts = printouts;
			if (__value_printouts != null) {
				sb.append("printouts")
						.append("=")
						.append(
								__value_printouts.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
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
			var __value_conditions = conditions;
			if (__value_conditions != null) {
				ctx.addParameter(
						"conditions",
						__value_conditions.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_parameters = parameters;
			if (__value_parameters != null) {
				ctx.addParameter(
						"parameters",
						__value_parameters.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_printouts = printouts;
			if (__value_printouts != null) {
				ctx.addParameter(
						"printouts",
						__value_printouts.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Askargs.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Askargs.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
