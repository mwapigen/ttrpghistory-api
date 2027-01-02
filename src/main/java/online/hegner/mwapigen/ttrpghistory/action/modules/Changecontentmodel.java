package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ChangecontentmodelModel;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Change the content model of a page
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/Help:ChangeContentModel">https://www.mediawiki.org/wiki/Special:MyLanguage/Help:ChangeContentModel</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiChangeContentModel.php">includes/Api/ApiChangeContentModel.php</a>
 */
public final class Changecontentmodel
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param model Content model of the new content.
	 */
	public static Changecontentmodel create(ChangecontentmodelModel model) {
		if (model == null) {
			throw new NullPointerException("model is marked non-null but is null");
		}
		return new Changecontentmodel(model);
	}

	private Changecontentmodel(ChangecontentmodelModel model) {
		if (model == null) {
			throw new NullPointerException("model is marked non-null but is null");
		}
		this.model = model;
	}

	@Nullable private Boolean bot;
	private ChangecontentmodelModel model;
	@Nullable private Long pageid;
	@Nullable private String summary;
	@Nullable private List<String> tags;
	@Nullable private String title;
	@Nullable private String token;

	/** Mark the content model change with a bot flag. */
	public Changecontentmodel bot(Boolean bot) {
		this.bot = bot;
		return this;
	}

	/** Mark the content model change with a bot flag. */
	@Nullable
	public Boolean getBot() {
		return this.bot;
	}

	/** Content model of the new content. */
	public ChangecontentmodelModel getModel() {
		return this.model;
	}

	/**
	 * Page ID of the page to change the contentmodel of. Cannot be used together with
	 * <var>title</var>.
	 */
	public Changecontentmodel pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/**
	 * Page ID of the page to change the contentmodel of. Cannot be used together with
	 * <var>title</var>.
	 */
	@Nullable
	public Long getPageid() {
		return this.pageid;
	}

	/** Edit summary and log entry reason */
	public Changecontentmodel summary(String summary) {
		this.summary = summary;
		return this;
	}

	/** Edit summary and log entry reason */
	@Nullable
	public String getSummary() {
		return this.summary;
	}

	/** Change tags to apply to the log entry and edit. */
	public Changecontentmodel tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry and edit. */
	public Changecontentmodel tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Change tags to apply to the log entry and edit. */
	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	/**
	 * Title of the page to change the contentmodel of. Cannot be used together with
	 * <var>pageid</var>.
	 */
	public Changecontentmodel title(String title) {
		this.title = title;
		return this;
	}

	/**
	 * Title of the page to change the contentmodel of. Cannot be used together with
	 * <var>pageid</var>.
	 */
	@Nullable
	public String getTitle() {
		return this.title;
	}

	public Changecontentmodel token(String token) {
		this.token = token;
		return this;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Changecontentmodel(");
		{
			var __value_bot = bot;
			if (__value_bot != null) {
				sb.append("bot").append("=").append(__value_bot.toString());
				sb.append(", ");
			}
		}
		{
			var __value_model = model;
			if (__value_model != null) {
				sb.append("model").append("=").append(__value_model.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				sb.append("pageid").append("=").append(__value_pageid.toString());
				sb.append(", ");
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				sb.append("summary").append("=").append(__value_summary);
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
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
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
			var __value_bot = bot;
			if (__value_bot != null) {
				ctx.addParameter("bot", __value_bot.toString());
			}
		}
		{
			var __value_model = model;
			if (__value_model != null) {
				ctx.addParameter("model", __value_model.getJsonValue());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_summary = summary;
			if (__value_summary != null) {
				ctx.addParameter("summary", __value_summary);
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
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
	public Module.Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Changecontentmodel.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Changecontentmodel.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
