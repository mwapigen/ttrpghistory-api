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
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryList.QueryListModule;

/**
 * List number of edits of given users.
 *
 * <p>Extension: EditCountNeue 0.4.3
 */
public final class QueryEditcount implements Module<ApiResponse>, QueryListModule<ApiResponse> {
	/**
	 * @param user The users to retrieve number of edits for.
	 */
	public static QueryEditcount create(String user) {
		if (user == null) {
			throw new NullPointerException("user is marked non-null but is null");
		}
		return new QueryEditcount(user);
	}

	private QueryEditcount(String user) {
		if (user == null) {
			throw new NullPointerException("user is marked non-null but is null");
		}
		this.user = List.of(user);
	}

	@Nullable private List<NS> namespace;
	private List<String> user;

	/** Only list number of edits in these namespaces. */
	public QueryEditcount namespace(NS namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list number of edits in these namespaces. */
	public QueryEditcount namespace(NS... namespace) {
		this.namespace = List.of(namespace);
		return this;
	}

	/** Only list number of edits in these namespaces. */
	@Nullable
	public List<NS> getNamespace() {
		return this.namespace;
	}

	/** The users to retrieve number of edits for. */
	public List<String> getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	@Override
	public long countResults(@Nullable JsonNode response) {
		if (response == null) return 0L;
		var value = response.path("editcount");
		if (value.isMissingNode() || value.isNull()) value = response.path("pages");
		if (value.isMissingNode() || value.isNull()) return 0L;
		return value.size();
	}

	public String toString() {
		var sb = new StringBuilder().append("QueryEditcount(");
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("ecnamespace")
						.append("=")
						.append(
								__value_namespace.stream()
										.map(v -> Integer.toString(v.getId()))
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("ecuser")
						.append("=")
						.append(__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter(
						"ecnamespace",
						__value_namespace.stream()
								.map(v -> Integer.toString(v.getId()))
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter(
						"ecuser",
						__value_user.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(QueryEditcount.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(QueryEditcount.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
