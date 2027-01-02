package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** revision meta-data */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1RevisionIdResponse extends AnyJson {
	/** The comment the author associated with the revision */
	private String comment;

	@JsonProperty("content_model")
	private String contentModel;

	/** The difference in size compared to the previous revision. */
	private Long delta;

	/** Revision id */
	private Long id;

	/** license information for the revision content */
	private License license;

	/** Whether the author of the revision conidered it minor. */
	private Boolean minor;

	/** the page the revision belongs to */
	private Page page;

	/** The size of the revision, in no particular measure. */
	private Long size;

	private Instant timestamp;

	/** The comment the author associated with the revision */
	public String getComment() {
		return this.comment;
	}

	public String getContentModel() {
		return this.contentModel;
	}

	/** The difference in size compared to the previous revision. */
	public Long getDelta() {
		return this.delta;
	}

	/** Revision id */
	public Long getId() {
		return this.id;
	}

	/** license information for the revision content */
	public License getLicense() {
		return this.license;
	}

	/** Whether the author of the revision conidered it minor. */
	public Boolean getMinor() {
		return this.minor;
	}

	/** the page the revision belongs to */
	public Page getPage() {
		return this.page;
	}

	/** The size of the revision, in no particular measure. */
	public Long getSize() {
		return this.size;
	}

	public Instant getTimestamp() {
		return this.timestamp;
	}

	/** The comment the author associated with the revision */
	public void setComment(String comment) {
		this.comment = comment;
	}

	public void setContentModel(String contentModel) {
		this.contentModel = contentModel;
	}

	/** The difference in size compared to the previous revision. */
	public void setDelta(Long delta) {
		this.delta = delta;
	}

	/** Revision id */
	public void setId(Long id) {
		this.id = id;
	}

	/** license information for the revision content */
	public void setLicense(License license) {
		this.license = license;
	}

	/** Whether the author of the revision conidered it minor. */
	public void setMinor(Boolean minor) {
		this.minor = minor;
	}

	/** the page the revision belongs to */
	public void setPage(Page page) {
		this.page = page;
	}

	/** The size of the revision, in no particular measure. */
	public void setSize(Long size) {
		this.size = size;
	}

	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof V1RevisionIdResponse)) return false;
		V1RevisionIdResponse other = (V1RevisionIdResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$delta = this.getDelta();
		Object other$delta = other.getDelta();
		if (this$delta == null ? other$delta != null : !this$delta.equals(other$delta))
			return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$minor = this.getMinor();
		Object other$minor = other.getMinor();
		if (this$minor == null ? other$minor != null : !this$minor.equals(other$minor))
			return false;
		Object this$size = this.getSize();
		Object other$size = other.getSize();
		if (this$size == null ? other$size != null : !this$size.equals(other$size)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$contentModel = this.getContentModel();
		Object other$contentModel = other.getContentModel();
		if (this$contentModel == null
				? other$contentModel != null
				: !this$contentModel.equals(other$contentModel)) return false;
		Object this$license = this.getLicense();
		Object other$license = other.getLicense();
		if (this$license == null ? other$license != null : !this$license.equals(other$license))
			return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof V1RevisionIdResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $delta = this.getDelta();
		result = result * PRIME + ($delta == null ? 43 : $delta.hashCode());
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $minor = this.getMinor();
		result = result * PRIME + ($minor == null ? 43 : $minor.hashCode());
		Object $size = this.getSize();
		result = result * PRIME + ($size == null ? 43 : $size.hashCode());
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $contentModel = this.getContentModel();
		result = result * PRIME + ($contentModel == null ? 43 : $contentModel.hashCode());
		Object $license = this.getLicense();
		result = result * PRIME + ($license == null ? 43 : $license.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "V1RevisionIdResponse(super="
				+ super.toString()
				+ ", comment="
				+ this.getComment()
				+ ", contentModel="
				+ this.getContentModel()
				+ ", delta="
				+ this.getDelta()
				+ ", id="
				+ this.getId()
				+ ", license="
				+ this.getLicense()
				+ ", minor="
				+ this.getMinor()
				+ ", page="
				+ this.getPage()
				+ ", size="
				+ this.getSize()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ")";
	}
}
