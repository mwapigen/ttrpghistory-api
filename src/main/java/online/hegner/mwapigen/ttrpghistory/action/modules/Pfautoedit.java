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
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/** Create or edit a page using a form defined by the Page Forms extension. */
public class Pfautoedit implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Pfautoedit create() {
		return new Pfautoedit();
	}

	private Pfautoedit() {}

	private @Nullable String form;
	private @Nullable String preload;
	private @Nullable String query;
	private @Nullable String target;

	/** The Page Forms form to use */
	public Pfautoedit form(String form) {
		this.form = form;
		return this;
	}

	/** The Page Forms form to use */
	public @Nullable String getForm() {
		return this.form;
	}

	/** The name of a page to preload in the form */
	public Pfautoedit preload(String preload) {
		this.preload = preload;
		return this;
	}

	/** The name of a page to preload in the form */
	public @Nullable String getPreload() {
		return this.preload;
	}

	/** The query string */
	public Pfautoedit query(String query) {
		this.query = query;
		return this;
	}

	/** The query string */
	public @Nullable String getQuery() {
		return this.query;
	}

	/** The name of the page to be created or edited */
	public Pfautoedit target(String target) {
		this.target = target;
		return this;
	}

	/** The name of the page to be created or edited */
	public @Nullable String getTarget() {
		return this.target;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Pfautoedit(");
		{
			var __value_form = form;
			if (__value_form != null) {
				sb.append("form").append("=").append(__value_form);
				sb.append(", ");
			}
		}
		{
			var __value_preload = preload;
			if (__value_preload != null) {
				sb.append("preload").append("=").append(__value_preload);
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
		{
			var __value_target = target;
			if (__value_target != null) {
				sb.append("target").append("=").append(__value_target);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_form = form;
			if (__value_form != null) {
				ctx.addParameter("form", __value_form);
			}
		}
		{
			var __value_preload = preload;
			if (__value_preload != null) {
				ctx.addParameter("preload", __value_preload);
			}
		}
		{
			var __value_query = query;
			if (__value_query != null) {
				ctx.addParameter("query", __value_query);
			}
		}
		{
			var __value_target = target;
			if (__value_target != null) {
				ctx.addParameter("target", __value_target);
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
			c.accept(Pfautoedit.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Pfautoedit.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
