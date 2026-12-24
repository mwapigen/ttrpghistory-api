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
import online.hegner.mwapigen.ttrpghistory.action.parameters.SmwtaskTask;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * API module to execute Semantic MediaWiki related tasks (for internal use only, not for public
 * use).
 *
 * <p>API documentation: <a
 * href="https://www.semantic-mediawiki.org/wiki/Help:API:smwtask">https://www.semantic-mediawiki.org/wiki/Help:API:smwtask</a>
 */
public class Smwtask implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param task Defines the task type
	 */
	public static Smwtask create(@NonNull SmwtaskTask task) {
		return new Smwtask(task);
	}

	private Smwtask(@NonNull SmwtaskTask task) {
		this.task = task;
	}

	private @Nullable String params;
	private SmwtaskTask task;
	private @Nullable String token;

	/** JSON encoded parameters that match the selected task type requirement */
	public Smwtask params(String params) {
		this.params = params;
		return this;
	}

	/** JSON encoded parameters that match the selected task type requirement */
	public @Nullable String getParams() {
		return this.params;
	}

	/** Defines the task type */
	public SmwtaskTask getTask() {
		return this.task;
	}

	public Smwtask token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Smwtask(");
		{
			var __value_params = params;
			if (__value_params != null) {
				sb.append("params").append("=").append(__value_params);
				sb.append(", ");
			}
		}
		{
			var __value_task = task;
			if (__value_task != null) {
				sb.append("task").append("=").append(__value_task.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_params = params;
			if (__value_params != null) {
				ctx.addParameter("params", __value_params);
			}
		}
		{
			var __value_task = task;
			if (__value_task != null) {
				ctx.addParameter("task", __value_task.getJsonValue());
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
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
			c.accept(Smwtask.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Smwtask.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
