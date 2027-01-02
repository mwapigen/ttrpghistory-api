package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.EchocreateeventSection;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Manually trigger a notification to a user
 *
 * <p>Extension: Echo (version unknown)
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API">https://www.mediawiki.org/wiki/Special:MyLanguage/Echo_(Notifications)/API</a>
 */
public final class Echocreateevent
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param content Body content of the notification
	 * @param header Header content of the notification
	 * @param section Section where notification would be delivered
	 */
	public static Echocreateevent create(
			String content, String header, EchocreateeventSection section) {
		if (content == null) {
			throw new NullPointerException("content is marked non-null but is null");
		}
		if (header == null) {
			throw new NullPointerException("header is marked non-null but is null");
		}
		if (section == null) {
			throw new NullPointerException("section is marked non-null but is null");
		}
		return new Echocreateevent(content, header, section);
	}

	private Echocreateevent(String content, String header, EchocreateeventSection section) {
		if (content == null) {
			throw new NullPointerException("content is marked non-null but is null");
		}
		if (header == null) {
			throw new NullPointerException("header is marked non-null but is null");
		}
		if (section == null) {
			throw new NullPointerException("section is marked non-null but is null");
		}
		this.content = content;
		this.header = header;
		this.section = section;
	}

	private String content;
	@Nullable private Boolean email;
	private String header;
	@Nullable private String page;
	private EchocreateeventSection section;
	@Nullable private String token;
	@Nullable private String user;

	/** Body content of the notification */
	public String getContent() {
		return this.content;
	}

	/** Whether to send an email as well */
	public Echocreateevent email(Boolean email) {
		this.email = email;
		return this;
	}

	/** Whether to send an email as well */
	@Nullable
	public Boolean getEmail() {
		return this.email;
	}

	/** Header content of the notification */
	public String getHeader() {
		return this.header;
	}

	/** Page to link to in the notification */
	public Echocreateevent page(String page) {
		this.page = page;
		return this;
	}

	/** Page to link to in the notification */
	@Nullable
	public String getPage() {
		return this.page;
	}

	/** Section where notification would be delivered */
	public EchocreateeventSection getSection() {
		return this.section;
	}

	public Echocreateevent token(String token) {
		this.token = token;
		return this;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	/** User to send the notification to */
	public Echocreateevent user(String user) {
		this.user = user;
		return this;
	}

	/** User to send the notification to */
	@Nullable
	public String getUser() {
		return this.user;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Echocreateevent(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("content").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_email = email;
			if (__value_email != null) {
				sb.append("email").append("=").append(__value_email.toString());
				sb.append(", ");
			}
		}
		{
			var __value_header = header;
			if (__value_header != null) {
				sb.append("header").append("=").append(__value_header);
				sb.append(", ");
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				sb.append("page").append("=").append(__value_page);
				sb.append(", ");
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				sb.append("section").append("=").append(__value_section.getJsonValue());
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
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_content = content;
			if (__value_content != null) {
				ctx.addParameter("content", __value_content);
			}
		}
		{
			var __value_email = email;
			if (__value_email != null) {
				ctx.addParameter("email", __value_email.toString());
			}
		}
		{
			var __value_header = header;
			if (__value_header != null) {
				ctx.addParameter("header", __value_header);
			}
		}
		{
			var __value_page = page;
			if (__value_page != null) {
				ctx.addParameter("page", __value_page);
			}
		}
		{
			var __value_section = section;
			if (__value_section != null) {
				ctx.addParameter("section", __value_section.getJsonValue());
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
	}

	private final Builder builder = new Builder();

	@Override
	public Module.Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Echocreateevent.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Echocreateevent.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
