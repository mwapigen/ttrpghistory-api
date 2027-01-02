package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Media links for the page */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleLinksMediaResponse extends AnyJson {
	/** Array of media used on the page */
	private List<GetV1PageTitleLinksMediaResponseFilesItem> files;

	/** Array of media used on the page */
	public List<GetV1PageTitleLinksMediaResponseFilesItem> getFiles() {
		return this.files;
	}

	/** Array of media used on the page */
	public void setFiles(List<GetV1PageTitleLinksMediaResponseFilesItem> files) {
		this.files = files;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1PageTitleLinksMediaResponse)) return false;
		GetV1PageTitleLinksMediaResponse other = (GetV1PageTitleLinksMediaResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$files = this.getFiles();
		Object other$files = other.getFiles();
		if (this$files == null ? other$files != null : !this$files.equals(other$files))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof GetV1PageTitleLinksMediaResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $files = this.getFiles();
		result = result * PRIME + ($files == null ? 43 : $files.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1PageTitleLinksMediaResponse(super="
				+ super.toString()
				+ ", files="
				+ this.getFiles()
				+ ")";
	}
}
