package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

/** Page without content */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleBareResponse extends AnyJson {
	/** Page content type */
	@JsonProperty("content_model")
	private String contentModel;

	/** API route to fetch the content of the page in HTML */
	@JsonProperty("html_url")
	private String htmlUrl;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** Information about the latest revision */
	private V1PageLatest latest;

	/** Information about the wiki's license */
	private License license;

	/** Page title */
	private PageTitle title;

	/** Page content type */
	public String getContentModel() {
		return this.contentModel;
	}

	/** API route to fetch the content of the page in HTML */
	public String getHtmlUrl() {
		return this.htmlUrl;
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

	/** Page title */
	public PageTitle getTitle() {
		return this.title;
	}

	/** Page content type */
	public void setContentModel(String contentModel) {
		this.contentModel = contentModel;
	}

	/** API route to fetch the content of the page in HTML */
	public void setHtmlUrl(String htmlUrl) {
		this.htmlUrl = htmlUrl;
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

	/** Page title */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1PageTitleBareResponse)) return false;
		GetV1PageTitleBareResponse other = (GetV1PageTitleBareResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$contentModel = this.getContentModel();
		Object other$contentModel = other.getContentModel();
		if (this$contentModel == null
				? other$contentModel != null
				: !this$contentModel.equals(other$contentModel)) return false;
		Object this$htmlUrl = this.getHtmlUrl();
		Object other$htmlUrl = other.getHtmlUrl();
		if (this$htmlUrl == null ? other$htmlUrl != null : !this$htmlUrl.equals(other$htmlUrl))
			return false;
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
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof GetV1PageTitleBareResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $contentModel = this.getContentModel();
		result = result * PRIME + ($contentModel == null ? 43 : $contentModel.hashCode());
		Object $htmlUrl = this.getHtmlUrl();
		result = result * PRIME + ($htmlUrl == null ? 43 : $htmlUrl.hashCode());
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $latest = this.getLatest();
		result = result * PRIME + ($latest == null ? 43 : $latest.hashCode());
		Object $license = this.getLicense();
		result = result * PRIME + ($license == null ? 43 : $license.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1PageTitleBareResponse(super="
				+ super.toString()
				+ ", contentModel="
				+ this.getContentModel()
				+ ", htmlUrl="
				+ this.getHtmlUrl()
				+ ", id="
				+ this.getId()
				+ ", key="
				+ this.getKey()
				+ ", latest="
				+ this.getLatest()
				+ ", license="
				+ this.getLicense()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
