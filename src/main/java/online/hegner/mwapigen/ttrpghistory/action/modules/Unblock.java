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

/**
 * Unblock a user.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Block">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Block</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUnblock.php">includes/Api/ApiUnblock.php</a>
 */
public class Unblock implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	public static Unblock create() {
		return new Unblock();
	}

	private Unblock() {}

	private @Nullable Long id;
	private @Nullable String reason;
	private @Nullable List<String> tags;
	private @Nullable String token;
	private @Nullable String user;
	private @Nullable Boolean watchuser;

	/**
	 * ID of the block to unblock (obtained through <kbd>list=blocks</kbd>). Cannot be used together
	 * with <var>user</var>.
	 */
	public Unblock id(Long id) {
		this.id = id;
		return this;
	}

	/**
	 * ID of the block to unblock (obtained through <kbd>list=blocks</kbd>). Cannot be used together
	 * with <var>user</var>.
	 */
	public @Nullable Long getId() {
		return this.id;
	}

	/** Reason for unblock. */
	public Unblock reason(String reason) {
		this.reason = reason;
		return this;
	}

	/** Reason for unblock. */
	public @Nullable String getReason() {
		return this.reason;
	}

	/** Change tags to apply to the entry in the block log. */
	public Unblock tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the block log. */
	public Unblock tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the entry in the block log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Unblock token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	/** User to unblock. Cannot be used together with <var>id</var>. */
	public Unblock user(String user) {
		this.user = user;
		return this;
	}

	/** User to unblock. Cannot be used together with <var>id</var>. */
	public @Nullable String getUser() {
		return this.user;
	}

	/** Watch the user's or IP address's user and talk pages. */
	public Unblock watchuser(Boolean watchuser) {
		this.watchuser = watchuser;
		return this;
	}

	/** Watch the user's or IP address's user and talk pages. */
	public @Nullable Boolean getWatchuser() {
		return this.watchuser;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Unblock(");
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id").append("=").append(__value_id.toString());
				sb.append(", ");
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				sb.append("reason").append("=").append(__value_reason);
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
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
		{
			var __value_user = user;
			if (__value_user != null) {
				sb.append("user").append("=").append(__value_user);
				sb.append(", ");
			}
		}
		{
			var __value_watchuser = watchuser;
			if (__value_watchuser != null) {
				sb.append("watchuser").append("=").append(__value_watchuser.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id.toString());
			}
		}
		{
			var __value_reason = reason;
			if (__value_reason != null) {
				ctx.addParameter("reason", __value_reason);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
		{
			var __value_user = user;
			if (__value_user != null) {
				ctx.addParameter("user", __value_user);
			}
		}
		{
			var __value_watchuser = watchuser;
			if (__value_watchuser != null) {
				ctx.addParameter("watchuser", __value_watchuser.toString());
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
			c.accept(Unblock.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Unblock.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
