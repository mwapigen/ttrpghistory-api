package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/** Extension: CustomExtension (version unknown) */
public final class Userbymail implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Userbymail create(String email) {
		if (email == null) {
			throw new NullPointerException("email is marked non-null but is null");
		}
		return new Userbymail(email);
	}

	private Userbymail(String email) {
		if (email == null) {
			throw new NullPointerException("email is marked non-null but is null");
		}
		this.email = email;
	}

	private String email;

	public String getEmail() {
		return this.email;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Userbymail(");
		{
			var __value_email = email;
			if (__value_email != null) {
				sb.append("email").append("=").append(__value_email);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_email = email;
			if (__value_email != null) {
				ctx.addParameter("email", __value_email);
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
			c.accept(Userbymail.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Userbymail.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
