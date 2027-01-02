package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/** Page with source (usually wikitext) */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1PageResponse extends AnyJson {
	/** Page content type */
	@JsonProperty("content_model")
	private String contentModel;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** Information about the latest revision */
	private V1PageLatest latest;

	/** Information about the wiki's license */
	private License license;

	/** Latest page content in the format specified by the content_model property */
	private String source;

	/** Page title */
	private PageTitle title;

	/** Page content type */
	public String getContentModel() {
		return this.contentModel;
	}

	/** Page identifier */
	public PageId getId() {
		return this.id;
	}

	/** Page title in URL-friendly format */
	public PageTitle getKey() {
		return this.key;
	}

	/** Information about the latest revision */
	public V1PageLatest getLatest() {
		return this.latest;
	}

	/** Information about the wiki's license */
	public License getLicense() {
		return this.license;
	}

	/** Latest page content in the format specified by the content_model property */
	public String getSource() {
		return this.source;
	}

	/** Page title */
	public PageTitle getTitle() {
		return this.title;
	}

	/** Page content type */
	public void setContentModel(String contentModel) {
		this.contentModel = contentModel;
	}

	/** Page identifier */
	public void setId(PageId id) {
		this.id = id;
	}

	/** Page title in URL-friendly format */
	public void setKey(PageTitle key) {
		this.key = key;
	}

	/** Information about the latest revision */
	public void setLatest(V1PageLatest latest) {
		this.latest = latest;
	}

	/** Information about the wiki's license */
	public void setLicense(License license) {
		this.license = license;
	}

	/** Latest page content in the format specified by the content_model property */
	public void setSource(String source) {
		this.source = source;
	}

	/** Page title */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof V1PageResponse)) return false;
		V1PageResponse other = (V1PageResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$contentModel = this.getContentModel();
		Object other$contentModel = other.getContentModel();
		if (this$contentModel == null
				? other$contentModel != null
				: !this$contentModel.equals(other$contentModel)) return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$key = this.getKey();
		Object other$key = other.getKey();
		if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
		Object this$latest = this.getLatest();
		Object other$latest = other.getLatest();
		if (this$latest == null ? other$latest != null : !this$latest.equals(other$latest))
			return false;
		Object this$license = this.getLicense();
		Object other$license = other.getLicense();
		if (this$license == null ? other$license != null : !this$license.equals(other$license))
			return false;
		Object this$source = this.getSource();
		Object other$source = other.getSource();
		if (this$source == null ? other$source != null : !this$source.equals(other$source))
			return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof V1PageResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $contentModel = this.getContentModel();
		result = result * PRIME + ($contentModel == null ? 43 : $contentModel.hashCode());
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $latest = this.getLatest();
		result = result * PRIME + ($latest == null ? 43 : $latest.hashCode());
		Object $license = this.getLicense();
		result = result * PRIME + ($license == null ? 43 : $license.hashCode());
		Object $source = this.getSource();
		result = result * PRIME + ($source == null ? 43 : $source.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "V1PageResponse(super="
				+ super.toString()
				+ ", contentModel="
				+ this.getContentModel()
				+ ", id="
				+ this.getId()
				+ ", key="
				+ this.getKey()
				+ ", latest="
				+ this.getLatest()
				+ ", license="
				+ this.getLicense()
				+ ", source="
				+ this.getSource()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
