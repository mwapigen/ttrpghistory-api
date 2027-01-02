package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.VeforallParsoidUtilsFrom;
import online.hegner.mwapigen.ttrpghistory.action.parameters.VeforallParsoidUtilsTo;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Convert text back and forth from Wikitext to HTML
 *
 * <p>Extension: VEForAll 0.5.2
 */
public final class VeforallParsoidUtils
		implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param content content to be converted
	 * @param from 'html' or 'wikitext'
	 * @param to 'html' or 'wikitext'
	 */
	public static VeforallParsoidUtils create(
			String content, VeforallParsoidUtilsFrom from, VeforallParsoidUtilsTo to) {
		if (content == null) {
			throw new NullPointerException("content is marked non-null but is null");
		}
		if (from == null) {
			throw new NullPointerException("from is marked non-null but is null");
		}
		if (to == null) {
			throw new NullPointerException("to is marked non-null but is null");
		}
		return new VeforallParsoidUtils(content, from, to);
	}

	private VeforallParsoidUtils(
			String content, VeforallParsoidUtilsFrom from, VeforallParsoidUtilsTo to) {
		if (content == null) {
			throw new NullPointerException("content is marked non-null but is null");
		}
		if (from == null) {
			throw new NullPointerException("from is marked non-null but is null");
		}
		if (to == null) {
			throw new NullPointerException("to is marked non-null but is null");
		}
		this.content = content;
		this.from = from;
		this.to = to;
	}

	private String content;
	private VeforallParsoidUtilsFrom from;
	@Nullable private Long pageid;
	@Nullable private String title;
	private VeforallParsoidUtilsTo to;

	/** content to be converted */
	public String getContent() {
		return this.content;
	}

	/** 'html' or 'wikitext' */
	public VeforallParsoidUtilsFrom getFrom() {
		return this.from;
	}

	/** page ID of the page holding the content */
	public VeforallParsoidUtils pageid(Long pageid) {
		this.pageid = pageid;
		return this;
	}

	/** page ID of the page holding the content */
	@Nullable
	public Long getPageid() {
		return this.pageid;
	}

	/** title of the page holding the content */
	public VeforallParsoidUtils title(String title) {
		this.title = title;
		return this;
	}

	/** title of the page holding the content */
	@Nullable
	public String getTitle() {
		return this.title;
	}

	/** 'html' or 'wikitext' */
	public VeforallParsoidUtilsTo getTo() {
		return this.to;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("VeforallParsoidUtils(");
		{
			var __value_content = content;
			if (__value_content != null) {
				sb.append("content").append("=").append(__value_content);
				sb.append(", ");
			}
		}
		{
			var __value_from = from;
			if (__value_from != null) {
				sb.append("from").append("=").append(__value_from.getJsonValue());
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
			var __value_title = title;
			if (__value_title != null) {
				sb.append("title").append("=").append(__value_title);
				sb.append(", ");
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				sb.append("to").append("=").append(__value_to.getJsonValue());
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
			var __value_from = from;
			if (__value_from != null) {
				ctx.addParameter("from", __value_from.getJsonValue());
			}
		}
		{
			var __value_pageid = pageid;
			if (__value_pageid != null) {
				ctx.addParameter("pageid", __value_pageid.toString());
			}
		}
		{
			var __value_title = title;
			if (__value_title != null) {
				ctx.addParameter("title", __value_title);
			}
		}
		{
			var __value_to = to;
			if (__value_to != null) {
				ctx.addParameter("to", __value_to.getJsonValue());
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
			c.accept(VeforallParsoidUtils.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(VeforallParsoidUtils.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
