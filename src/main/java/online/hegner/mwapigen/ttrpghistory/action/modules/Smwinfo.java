package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.SmwinfoInfo;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * API module to retrieve information about Semantic MediaWiki statistics and other meta
 * information.
 *
 * <p>Extension: Semantic MediaWiki 7.4.1
 */
public final class Smwinfo implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Smwinfo create() {
		return new Smwinfo();
	}

	private Smwinfo() {}

	private @Nullable List<SmwinfoInfo> info;

	/** The info to provide. */
	public Smwinfo info(SmwinfoInfo info) {
		this.info = List.of(info);
		return this;
	}

	/** The info to provide. */
	public Smwinfo info(SmwinfoInfo... info) {
		this.info = List.of(info);
		return this;
	}

	/** The info to provide. */
	public @Nullable List<SmwinfoInfo> getInfo() {
		return this.info;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Smwinfo(");
		{
			var __value_info = info;
			if (__value_info != null) {
				sb.append("info")
						.append("=")
						.append(
								__value_info.stream()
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
			var __value_info = info;
			if (__value_info != null) {
				ctx.addParameter(
						"info",
						__value_info.stream()
								.map(v -> v.getJsonValue())
								.collect(Collectors.joining("|")));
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
			c.accept(Smwinfo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Smwinfo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
