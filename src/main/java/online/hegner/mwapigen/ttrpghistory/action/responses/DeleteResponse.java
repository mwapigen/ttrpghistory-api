package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Delete">action=delete</a>. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiDelete.php">includes/Api/ApiDelete.php</a>.
 */
public class DeleteResponse extends AnyJson implements ApiResponse {
	@JsonProperty("title")
	private PageTitle page;

	@Nullable private String reason;
	@Nullable private Long logid;

	/** true when the deletion was scheduled instead of performed */
	@Nullable private Boolean scheduled;

	/** Returns the referenced page. */
	@JsonIgnore
	public PageTitle getPage() {
		return page;
	}

	/** Sets the referenced page. */
	public void setPage(PageTitle page) {
		this.page = page;
	}

	@Nullable
	public String getReason() {
		return this.reason;
	}

	@Nullable
	public Long getLogid() {
		return this.logid;
	}

	/** true when the deletion was scheduled instead of performed */
	@Nullable
	public Boolean getScheduled() {
		return this.scheduled;
	}

	public void setReason(@Nullable String reason) {
		this.reason = reason;
	}

	public void setLogid(@Nullable Long logid) {
		this.logid = logid;
	}

	/** true when the deletion was scheduled instead of performed */
	public void setScheduled(@Nullable Boolean scheduled) {
		this.scheduled = scheduled;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof DeleteResponse)) return false;
		DeleteResponse other = (DeleteResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$logid = this.getLogid();
		Object other$logid = other.getLogid();
		if (this$logid == null ? other$logid != null : !this$logid.equals(other$logid))
			return false;
		Object this$scheduled = this.getScheduled();
		Object other$scheduled = other.getScheduled();
		if (this$scheduled == null
				? other$scheduled != null
				: !this$scheduled.equals(other$scheduled)) return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$reason = this.getReason();
		Object other$reason = other.getReason();
		if (this$reason == null ? other$reason != null : !this$reason.equals(other$reason))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof DeleteResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $logid = this.getLogid();
		result = result * PRIME + ($logid == null ? 43 : $logid.hashCode());
		Object $scheduled = this.getScheduled();
		result = result * PRIME + ($scheduled == null ? 43 : $scheduled.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $reason = this.getReason();
		result = result * PRIME + ($reason == null ? 43 : $reason.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "DeleteResponse(super="
				+ super.toString()
				+ ", page="
				+ this.getPage()
				+ ", reason="
				+ this.getReason()
				+ ", logid="
				+ this.getLogid()
				+ ", scheduled="
				+ this.getScheduled()
				+ ")";
	}
}
