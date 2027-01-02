package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Dump of CirrusSearch profiles for this wiki.
 *
 * <p>Extension: CirrusSearch (version unknown)
 */
public final class CirrusProfilesDump
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static CirrusProfilesDump create() {
		return new CirrusProfilesDump();
	}

	private CirrusProfilesDump() {}

	private @Nullable Boolean verbose;

	/** Dump the profiles content */
	public CirrusProfilesDump verbose(Boolean verbose) {
		this.verbose = verbose;
		return this;
	}

	/** Dump the profiles content */
	public @Nullable Boolean getVerbose() {
		return this.verbose;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("CirrusProfilesDump(");
		{
			var __value_verbose = verbose;
			if (__value_verbose != null) {
				sb.append("verbose").append("=").append(__value_verbose.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_verbose = verbose;
			if (__value_verbose != null) {
				ctx.addParameter("verbose", __value_verbose.toString());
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
			c.accept(CirrusProfilesDump.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(CirrusProfilesDump.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
