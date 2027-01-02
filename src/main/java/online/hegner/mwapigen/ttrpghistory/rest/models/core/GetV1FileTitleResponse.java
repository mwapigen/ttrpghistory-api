package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

/** Information about the file */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1FileTitleResponse extends AnyJson {
	/** URL for the page describing the file, including license information and other metadata */
	@JsonProperty("file_description_url")
	private String fileDescriptionUrl;

	/** Information about the latest revision to the file */
	private V1Latest latest;

	/** Original file details */
	private Original original;

	/**
	 * Information about the file's preferred preview format, original format, and thumbnail format
	 */
	private Original preferred;

	/** Thumbnail information */
	private Original thumbnail;

	/** File title */
	private PageTitle title;

	/** URL for the page describing the file, including license information and other metadata */
	public String getFileDescriptionUrl() {
		return this.fileDescriptionUrl;
	}

	/** Information about the latest revision to the file */
	public V1Latest getLatest() {
		return this.latest;
	}

	/** Original file details */
	public Original getOriginal() {
		return this.original;
	}

	/**
	 * Information about the file's preferred preview format, original format, and thumbnail format
	 */
	public Original getPreferred() {
		return this.preferred;
	}

	/** Thumbnail information */
	public Original getThumbnail() {
		return this.thumbnail;
	}

	/** File title */
	public PageTitle getTitle() {
		return this.title;
	}

	/** URL for the page describing the file, including license information and other metadata */
	public void setFileDescriptionUrl(String fileDescriptionUrl) {
		this.fileDescriptionUrl = fileDescriptionUrl;
	}

	/** Information about the latest revision to the file */
	public void setLatest(V1Latest latest) {
		this.latest = latest;
	}

	/** Original file details */
	public void setOriginal(Original original) {
		this.original = original;
	}

	/**
	 * Information about the file's preferred preview format, original format, and thumbnail format
	 */
	public void setPreferred(Original preferred) {
		this.preferred = preferred;
	}

	/** Thumbnail information */
	public void setThumbnail(Original thumbnail) {
		this.thumbnail = thumbnail;
	}

	/** File title */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1FileTitleResponse)) return false;
		GetV1FileTitleResponse other = (GetV1FileTitleResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$fileDescriptionUrl = this.getFileDescriptionUrl();
		Object other$fileDescriptionUrl = other.getFileDescriptionUrl();
		if (this$fileDescriptionUrl == null
				? other$fileDescriptionUrl != null
				: !this$fileDescriptionUrl.equals(other$fileDescriptionUrl)) return false;
		Object this$latest = this.getLatest();
		Object other$latest = other.getLatest();
		if (this$latest == null ? other$latest != null : !this$latest.equals(other$latest))
			return false;
		Object this$original = this.getOriginal();
		Object other$original = other.getOriginal();
		if (this$original == null ? other$original != null : !this$original.equals(other$original))
			return false;
		Object this$preferred = this.getPreferred();
		Object other$preferred = other.getPreferred();
		if (this$preferred == null
				? other$preferred != null
				: !this$preferred.equals(other$preferred)) return false;
		Object this$thumbnail = this.getThumbnail();
		Object other$thumbnail = other.getThumbnail();
		if (this$thumbnail == null
				? other$thumbnail != null
				: !this$thumbnail.equals(other$thumbnail)) return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof GetV1FileTitleResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $fileDescriptionUrl = this.getFileDescriptionUrl();
		result =
				result * PRIME
						+ ($fileDescriptionUrl == null ? 43 : $fileDescriptionUrl.hashCode());
		Object $latest = this.getLatest();
		result = result * PRIME + ($latest == null ? 43 : $latest.hashCode());
		Object $original = this.getOriginal();
		result = result * PRIME + ($original == null ? 43 : $original.hashCode());
		Object $preferred = this.getPreferred();
		result = result * PRIME + ($preferred == null ? 43 : $preferred.hashCode());
		Object $thumbnail = this.getThumbnail();
		result = result * PRIME + ($thumbnail == null ? 43 : $thumbnail.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1FileTitleResponse(super="
				+ super.toString()
				+ ", fileDescriptionUrl="
				+ this.getFileDescriptionUrl()
				+ ", latest="
				+ this.getLatest()
				+ ", original="
				+ this.getOriginal()
				+ ", preferred="
				+ this.getPreferred()
				+ ", thumbnail="
				+ this.getThumbnail()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
