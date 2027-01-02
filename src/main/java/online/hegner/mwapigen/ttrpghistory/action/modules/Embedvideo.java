package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Get generated video embed code for given parameters.
 *
 * <p>Extension: EmbedVideo 4.3.0
 */
public final class Embedvideo implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	/**
	 * @param id The ID of the video for that service
	 * @param service Name of the service (youtube, twitch, etc)
	 */
	public static Embedvideo create(String id, String service) {
		if (id == null) {
			throw new NullPointerException("id is marked non-null but is null");
		}
		if (service == null) {
			throw new NullPointerException("service is marked non-null but is null");
		}
		return new Embedvideo(id, service);
	}

	private Embedvideo(String id, String service) {
		if (id == null) {
			throw new NullPointerException("id is marked non-null but is null");
		}
		if (service == null) {
			throw new NullPointerException("service is marked non-null but is null");
		}
		this.id = id;
		this.service = service;
	}

	@Nullable private String alignment;
	@Nullable private String autoresize;
	@Nullable private String container;
	@Nullable private String description;
	@Nullable private String dimensions;
	private String id;
	private String service;
	@Nullable private String urlargs;
	@Nullable private String valignment;

	/** Alignment of video */
	public Embedvideo alignment(String alignment) {
		this.alignment = alignment;
		return this;
	}

	/** Alignment of video */
	@Nullable
	public String getAlignment() {
		return this.alignment;
	}

	/** Auto resize video? (true or false) */
	public Embedvideo autoresize(String autoresize) {
		this.autoresize = autoresize;
		return this;
	}

	/** Auto resize video? (true or false) */
	@Nullable
	public String getAutoresize() {
		return this.autoresize;
	}

	/** Accepts frame, or leave empty */
	public Embedvideo container(String container) {
		this.container = container;
		return this;
	}

	/** Accepts frame, or leave empty */
	@Nullable
	public String getContainer() {
		return this.container;
	}

	/** Description of video */
	public Embedvideo description(String description) {
		this.description = description;
		return this;
	}

	/** Description of video */
	@Nullable
	public String getDescription() {
		return this.description;
	}

	/** Either a numeric width (100) or width by height (100x100) */
	public Embedvideo dimensions(String dimensions) {
		this.dimensions = dimensions;
		return this;
	}

	/** Either a numeric width (100) or width by height (100x100) */
	@Nullable
	public String getDimensions() {
		return this.dimensions;
	}

	/** The ID of the video for that service */
	public String getId() {
		return this.id;
	}

	/** Name of the service (youtube, twitch, etc) */
	public String getService() {
		return this.service;
	}

	/** Additional arguments to pass in the video url (for some services) */
	public Embedvideo urlargs(String urlargs) {
		this.urlargs = urlargs;
		return this;
	}

	/** Additional arguments to pass in the video url (for some services) */
	@Nullable
	public String getUrlargs() {
		return this.urlargs;
	}

	/** Vertical alignment of video */
	public Embedvideo valignment(String valignment) {
		this.valignment = valignment;
		return this;
	}

	/** Vertical alignment of video */
	@Nullable
	public String getValignment() {
		return this.valignment;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Embedvideo(");
		{
			var __value_alignment = alignment;
			if (__value_alignment != null) {
				sb.append("alignment").append("=").append(__value_alignment);
				sb.append(", ");
			}
		}
		{
			var __value_autoresize = autoresize;
			if (__value_autoresize != null) {
				sb.append("autoresize").append("=").append(__value_autoresize);
				sb.append(", ");
			}
		}
		{
			var __value_container = container;
			if (__value_container != null) {
				sb.append("container").append("=").append(__value_container);
				sb.append(", ");
			}
		}
		{
			var __value_description = description;
			if (__value_description != null) {
				sb.append("description").append("=").append(__value_description);
				sb.append(", ");
			}
		}
		{
			var __value_dimensions = dimensions;
			if (__value_dimensions != null) {
				sb.append("dimensions").append("=").append(__value_dimensions);
				sb.append(", ");
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				sb.append("id").append("=").append(__value_id);
				sb.append(", ");
			}
		}
		{
			var __value_service = service;
			if (__value_service != null) {
				sb.append("service").append("=").append(__value_service);
				sb.append(", ");
			}
		}
		{
			var __value_urlargs = urlargs;
			if (__value_urlargs != null) {
				sb.append("urlargs").append("=").append(__value_urlargs);
				sb.append(", ");
			}
		}
		{
			var __value_valignment = valignment;
			if (__value_valignment != null) {
				sb.append("valignment").append("=").append(__value_valignment);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_alignment = alignment;
			if (__value_alignment != null) {
				ctx.addParameter("alignment", __value_alignment);
			}
		}
		{
			var __value_autoresize = autoresize;
			if (__value_autoresize != null) {
				ctx.addParameter("autoresize", __value_autoresize);
			}
		}
		{
			var __value_container = container;
			if (__value_container != null) {
				ctx.addParameter("container", __value_container);
			}
		}
		{
			var __value_description = description;
			if (__value_description != null) {
				ctx.addParameter("description", __value_description);
			}
		}
		{
			var __value_dimensions = dimensions;
			if (__value_dimensions != null) {
				ctx.addParameter("dimensions", __value_dimensions);
			}
		}
		{
			var __value_id = id;
			if (__value_id != null) {
				ctx.addParameter("id", __value_id);
			}
		}
		{
			var __value_service = service;
			if (__value_service != null) {
				ctx.addParameter("service", __value_service);
			}
		}
		{
			var __value_urlargs = urlargs;
			if (__value_urlargs != null) {
				ctx.addParameter("urlargs", __value_urlargs);
			}
		}
		{
			var __value_valignment = valignment;
			if (__value_valignment != null) {
				ctx.addParameter("valignment", __value_valignment);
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
			c.accept(Embedvideo.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Embedvideo.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
