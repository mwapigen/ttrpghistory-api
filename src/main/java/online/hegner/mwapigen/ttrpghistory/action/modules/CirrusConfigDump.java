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
import online.hegner.mwapigen.ttrpghistory.action.parameters.CirrusConfigDumpProp;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/** Dump of CirrusSearch configuration. */
public class CirrusConfigDump implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static CirrusConfigDump create() {
		return new CirrusConfigDump();
	}

	private CirrusConfigDump() {}

	private @Nullable List<CirrusConfigDumpProp> prop;

	/** Type of configuration variables to dump */
	public CirrusConfigDump prop(CirrusConfigDumpProp prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Type of configuration variables to dump */
	public CirrusConfigDump prop(CirrusConfigDumpProp... prop) {
		this.prop = List.of(prop);
		return this;
	}

	/** Type of configuration variables to dump */
	public @Nullable List<CirrusConfigDumpProp> getProp() {
		return this.prop;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("CirrusConfigDump(");
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				sb.append("prop")
						.append("=")
						.append(
								__value_prop.stream()
										.map(v -> v.getJsonValue())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_prop = prop;
			if (__value_prop != null) {
				ctx.addParameter(
						"prop",
						__value_prop.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(CirrusConfigDump.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(CirrusConfigDump.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
