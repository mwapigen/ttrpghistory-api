package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Page revision history */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleHistoryResponse extends AnyJson {
	/** URL to the latest revision of the page */
	private String latest;

	/** List of revisions of the page */
	private List<GetV1PageTitleHistoryResponseRevisionsItem> revisions;

	/** URL to the latest revision of the page */
	public String getLatest() {
		return this.latest;
	}

	/** List of revisions of the page */
	public List<GetV1PageTitleHistoryResponseRevisionsItem> getRevisions() {
		return this.revisions;
	}

	/** URL to the latest revision of the page */
	public void setLatest(String latest) {
		this.latest = latest;
	}

	/** List of revisions of the page */
	public void setRevisions(List<GetV1PageTitleHistoryResponseRevisionsItem> revisions) {
		this.revisions = revisions;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1PageTitleHistoryResponse)) return false;
		GetV1PageTitleHistoryResponse other = (GetV1PageTitleHistoryResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$latest = this.getLatest();
		Object other$latest = other.getLatest();
		if (this$latest == null ? other$latest != null : !this$latest.equals(other$latest))
			return false;
		Object this$revisions = this.getRevisions();
		Object other$revisions = other.getRevisions();
		if (this$revisions == null
				? other$revisions != null
				: !this$revisions.equals(other$revisions)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof GetV1PageTitleHistoryResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $latest = this.getLatest();
		result = result * PRIME + ($latest == null ? 43 : $latest.hashCode());
		Object $revisions = this.getRevisions();
		result = result * PRIME + ($revisions == null ? 43 : $revisions.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1PageTitleHistoryResponse(super="
				+ super.toString()
				+ ", latest="
				+ this.getLatest()
				+ ", revisions="
				+ this.getRevisions()
				+ ")";
	}
}
