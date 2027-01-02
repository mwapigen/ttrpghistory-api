package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Original file details */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Original extends AnyJson {
	/** The length of the video, audio, or multimedia file or null for other media types */
	private Double duration;

	/** Maximum recommended image height in pixels or null if not available */
	private Long height;

	/** The file type */
	private String mediatype;

	/** File size in bytes or null if not available */
	private Long size;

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
	public String getMediatype() {
		return this.mediatype;
	}

	/** File size in bytes or null if not available */
	public Long getSize() {
		return this.size;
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
	public void setMediatype(String mediatype) {
		this.mediatype = mediatype;
	}

	/** File size in bytes or null if not available */
	public void setSize(Long size) {
		this.size = size;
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
		if (!(o instanceof Original)) return false;
		Original other = (Original) o;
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
		Object this$size = this.getSize();
		Object other$size = other.getSize();
		if (this$size == null ? other$size != null : !this$size.equals(other$size)) return false;
		Object this$width = this.getWidth();
		Object other$width = other.getWidth();
		if (this$width == null ? other$width != null : !this$width.equals(other$width))
			return false;
		Object this$mediatype = this.getMediatype();
		Object other$mediatype = other.getMediatype();
		if (this$mediatype == null
				? other$mediatype != null
				: !this$mediatype.equals(other$mediatype)) return false;
		Object this$url = this.getUrl();
		Object other$url = other.getUrl();
		if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Original;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $duration = this.getDuration();
		result = result * PRIME + ($duration == null ? 43 : $duration.hashCode());
		Object $height = this.getHeight();
		result = result * PRIME + ($height == null ? 43 : $height.hashCode());
		Object $size = this.getSize();
		result = result * PRIME + ($size == null ? 43 : $size.hashCode());
		Object $width = this.getWidth();
		result = result * PRIME + ($width == null ? 43 : $width.hashCode());
		Object $mediatype = this.getMediatype();
		result = result * PRIME + ($mediatype == null ? 43 : $mediatype.hashCode());
		Object $url = this.getUrl();
		result = result * PRIME + ($url == null ? 43 : $url.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Original(super="
				+ super.toString()
				+ ", duration="
				+ this.getDuration()
				+ ", height="
				+ this.getHeight()
				+ ", mediatype="
				+ this.getMediatype()
				+ ", size="
				+ this.getSize()
				+ ", url="
				+ this.getUrl()
				+ ", width="
				+ this.getWidth()
				+ ")";
	}
}
