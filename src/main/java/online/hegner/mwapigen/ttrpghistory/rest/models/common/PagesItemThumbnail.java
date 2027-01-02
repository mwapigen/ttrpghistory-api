package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagesItemThumbnail extends AnyJson {
	/** The length of the video, audio, or multimedia file or null for other media types */
	private Double duration;

	/** Maximum recommended image height in pixels or null if not available */
	private Long height;

	/** The file type */
	private String mimetype;

	/** URL to download the file */
	private String url;

	/** Maximum recommended image width in pixels or null if not available */
	private Long width;

	/** The length of the video, audio, or multimedia file or null for other media types */
	public Double getDuration() {
		return this.duration;
	}

	/** Maximum recommended image height in pixels or null if not available */
	public Long getHeight() {
		return this.height;
	}

	/** The file type */
	public String getMimetype() {
		return this.mimetype;
	}

	/** URL to download the file */
	public String getUrl() {
		return this.url;
	}

	/** Maximum recommended image width in pixels or null if not available */
	public Long getWidth() {
		return this.width;
	}

	/** The length of the video, audio, or multimedia file or null for other media types */
	public void setDuration(Double duration) {
		this.duration = duration;
	}

	/** Maximum recommended image height in pixels or null if not available */
	public void setHeight(Long height) {
		this.height = height;
	}

	/** The file type */
	public void setMimetype(String mimetype) {
		this.mimetype = mimetype;
	}

	/** URL to download the file */
	public void setUrl(String url) {
		this.url = url;
	}

	/** Maximum recommended image width in pixels or null if not available */
	public void setWidth(Long width) {
		this.width = width;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PagesItemThumbnail)) return false;
		PagesItemThumbnail other = (PagesItemThumbnail) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$duration = this.getDuration();
		Object other$duration = other.getDuration();
		if (this$duration == null ? other$duration != null : !this$duration.equals(other$duration))
			return false;
		Object this$height = this.getHeight();
		Object other$height = other.getHeight();
		if (this$height == null ? other$height != null : !this$height.equals(other$height))
			return false;
		Object this$width = this.getWidth();
		Object other$width = other.getWidth();
		if (this$width == null ? other$width != null : !this$width.equals(other$width))
			return false;
		Object this$mimetype = this.getMimetype();
		Object other$mimetype = other.getMimetype();
		if (this$mimetype == null ? other$mimetype != null : !this$mimetype.equals(other$mimetype))
			return false;
		Object this$url = this.getUrl();
		Object other$url = other.getUrl();
		if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PagesItemThumbnail;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $duration = this.getDuration();
		result = result * PRIME + ($duration == null ? 43 : $duration.hashCode());
		Object $height = this.getHeight();
		result = result * PRIME + ($height == null ? 43 : $height.hashCode());
		Object $width = this.getWidth();
		result = result * PRIME + ($width == null ? 43 : $width.hashCode());
		Object $mimetype = this.getMimetype();
		result = result * PRIME + ($mimetype == null ? 43 : $mimetype.hashCode());
		Object $url = this.getUrl();
		result = result * PRIME + ($url == null ? 43 : $url.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PagesItemThumbnail(super="
				+ super.toString()
				+ ", duration="
				+ this.getDuration()
				+ ", height="
				+ this.getHeight()
				+ ", mimetype="
				+ this.getMimetype()
				+ ", url="
				+ this.getUrl()
				+ ", width="
				+ this.getWidth()
				+ ")";
	}
}
