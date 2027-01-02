package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Dump of CirrusSearch settings for this wiki.
 *
 * <p>Extension: CirrusSearch (version unknown)
 */
public final class CirrusSettingsDump
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static CirrusSettingsDump create() {
		return new CirrusSettingsDump();
	}

	private CirrusSettingsDump() {}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("CirrusSettingsDump(");
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {}

	private final Builder builder = new Builder();

	@Override
	public Module.Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(CirrusSettingsDump.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(CirrusSettingsDump.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
