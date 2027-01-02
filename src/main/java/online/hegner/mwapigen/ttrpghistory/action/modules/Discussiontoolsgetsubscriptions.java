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
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Get the subscription statuses of given topics.
 *
 * <p>Extension: Discussion tools 0.0.0
 */
public final class Discussiontoolsgetsubscriptions
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param commentname Names of the topics to check
	 */
	public static Discussiontoolsgetsubscriptions create(String commentname) {
		if (commentname == null) {
			throw new NullPointerException("commentname is marked non-null but is null");
		}
		return new Discussiontoolsgetsubscriptions(commentname);
	}

	private Discussiontoolsgetsubscriptions(String commentname) {
		if (commentname == null) {
			throw new NullPointerException("commentname is marked non-null but is null");
		}
		this.commentname = List.of(commentname);
	}

	private List<String> commentname;

	/** Names of the topics to check */
	public List<String> getCommentname() {
		return this.commentname;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Discussiontoolsgetsubscriptions(");
		{
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				sb.append("commentname")
						.append("=")
						.append(
								__value_commentname.stream()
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
			var __value_commentname = commentname;
			if (__value_commentname != null) {
				ctx.addParameter(
						"commentname",
						__value_commentname.stream().map(v -> v).collect(Collectors.joining("|")));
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
			c.accept(Discussiontoolsgetsubscriptions.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Discussiontoolsgetsubscriptions.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
