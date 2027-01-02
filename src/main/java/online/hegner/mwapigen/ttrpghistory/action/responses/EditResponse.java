package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.Exceptions;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRefFull;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Edit">action=edit</a>. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiEditPage.php">includes/Api/ApiEditPage.php</a>.
 * Optional numeric/boolean fields are boxed so that {@code null} means "not returned", which
 * matters for {@code nochange} edits.
 */
public class EditResponse extends AnyJson implements ApiResponse {
	/** Possible outcomes of an edit request. */
	public enum Result {
		Success,
		Failure;
	}

	private Result result;
	@JsonUnwrapped private PageRefFull page;
	private String contentmodel;
	@Nullable private Long oldrevid;
	@Nullable private Long newrevid;
	@Nullable private Instant newtimestamp;
	@Nullable private Boolean watched;

	/** ISO-8601 timestamp or {@code "infinity"} */
	@Nullable private String watchlistexpiry;

	@JsonProperty("new")
	@Nullable
	private Boolean isNew;

	@Nullable private Boolean nochange;
	@Nullable private Boolean tempusercreated;
	@Nullable private String tempusercreatedredirect;

	/** {@inheritDoc} */
	@Override
	public void validate() {
		if (result != Result.Success) {
			throw new Exceptions.ValidationException("Unsuccessful edit", this);
		}
	}

	public Result getResult() {
		return this.result;
	}

	public PageRefFull getPage() {
		return this.page;
	}

	public String getContentmodel() {
		return this.contentmodel;
	}

	@Nullable
	public Long getOldrevid() {
		return this.oldrevid;
	}

	@Nullable
	public Long getNewrevid() {
		return this.newrevid;
	}

	@Nullable
	public Instant getNewtimestamp() {
		return this.newtimestamp;
	}

	@Nullable
	public Boolean getWatched() {
		return this.watched;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	@Nullable
	public String getWatchlistexpiry() {
		return this.watchlistexpiry;
	}

	@Nullable
	public Boolean getIsNew() {
		return this.isNew;
	}

	@Nullable
	public Boolean getNochange() {
		return this.nochange;
	}

	@Nullable
	public Boolean getTempusercreated() {
		return this.tempusercreated;
	}

	@Nullable
	public String getTempusercreatedredirect() {
		return this.tempusercreatedredirect;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public void setPage(PageRefFull page) {
		this.page = page;
	}

	public void setContentmodel(String contentmodel) {
		this.contentmodel = contentmodel;
	}

	public void setOldrevid(@Nullable Long oldrevid) {
		this.oldrevid = oldrevid;
	}

	public void setNewrevid(@Nullable Long newrevid) {
		this.newrevid = newrevid;
	}

	public void setNewtimestamp(@Nullable Instant newtimestamp) {
		this.newtimestamp = newtimestamp;
	}

	public void setWatched(@Nullable Boolean watched) {
		this.watched = watched;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	public void setWatchlistexpiry(@Nullable String watchlistexpiry) {
		this.watchlistexpiry = watchlistexpiry;
	}

	public void setIsNew(@Nullable Boolean isNew) {
		this.isNew = isNew;
	}

	public void setNochange(@Nullable Boolean nochange) {
		this.nochange = nochange;
	}

	public void setTempusercreated(@Nullable Boolean tempusercreated) {
		this.tempusercreated = tempusercreated;
	}

	public void setTempusercreatedredirect(@Nullable String tempusercreatedredirect) {
		this.tempusercreatedredirect = tempusercreatedredirect;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof EditResponse)) return false;
		EditResponse other = (EditResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$oldrevid = this.getOldrevid();
		Object other$oldrevid = other.getOldrevid();
		if (this$oldrevid == null ? other$oldrevid != null : !this$oldrevid.equals(other$oldrevid))
			return false;
		Object this$newrevid = this.getNewrevid();
		Object other$newrevid = other.getNewrevid();
		if (this$newrevid == null ? other$newrevid != null : !this$newrevid.equals(other$newrevid))
			return false;
		Object this$watched = this.getWatched();
		Object other$watched = other.getWatched();
		if (this$watched == null ? other$watched != null : !this$watched.equals(other$watched))
			return false;
		Object this$isNew = this.getIsNew();
		Object other$isNew = other.getIsNew();
		if (this$isNew == null ? other$isNew != null : !this$isNew.equals(other$isNew))
			return false;
		Object this$nochange = this.getNochange();
		Object other$nochange = other.getNochange();
		if (this$nochange == null ? other$nochange != null : !this$nochange.equals(other$nochange))
			return false;
		Object this$tempusercreated = this.getTempusercreated();
		Object other$tempusercreated = other.getTempusercreated();
		if (this$tempusercreated == null
				? other$tempusercreated != null
				: !this$tempusercreated.equals(other$tempusercreated)) return false;
		Object this$result = this.getResult();
		Object other$result = other.getResult();
		if (this$result == null ? other$result != null : !this$result.equals(other$result))
			return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$contentmodel = this.getContentmodel();
		Object other$contentmodel = other.getContentmodel();
		if (this$contentmodel == null
				? other$contentmodel != null
				: !this$contentmodel.equals(other$contentmodel)) return false;
		Object this$newtimestamp = this.getNewtimestamp();
		Object other$newtimestamp = other.getNewtimestamp();
		if (this$newtimestamp == null
				? other$newtimestamp != null
				: !this$newtimestamp.equals(other$newtimestamp)) return false;
		Object this$watchlistexpiry = this.getWatchlistexpiry();
		Object other$watchlistexpiry = other.getWatchlistexpiry();
		if (this$watchlistexpiry == null
				? other$watchlistexpiry != null
				: !this$watchlistexpiry.equals(other$watchlistexpiry)) return false;
		Object this$tempusercreatedredirect = this.getTempusercreatedredirect();
		Object other$tempusercreatedredirect = other.getTempusercreatedredirect();
		if (this$tempusercreatedredirect == null
				? other$tempusercreatedredirect != null
				: !this$tempusercreatedredirect.equals(other$tempusercreatedredirect)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof EditResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $oldrevid = this.getOldrevid();
		result = result * PRIME + ($oldrevid == null ? 43 : $oldrevid.hashCode());
		Object $newrevid = this.getNewrevid();
		result = result * PRIME + ($newrevid == null ? 43 : $newrevid.hashCode());
		Object $watched = this.getWatched();
		result = result * PRIME + ($watched == null ? 43 : $watched.hashCode());
		Object $isNew = this.getIsNew();
		result = result * PRIME + ($isNew == null ? 43 : $isNew.hashCode());
		Object $nochange = this.getNochange();
		result = result * PRIME + ($nochange == null ? 43 : $nochange.hashCode());
		Object $tempusercreated = this.getTempusercreated();
		result = result * PRIME + ($tempusercreated == null ? 43 : $tempusercreated.hashCode());
		Object $result = this.getResult();
		result = result * PRIME + ($result == null ? 43 : $result.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $contentmodel = this.getContentmodel();
		result = result * PRIME + ($contentmodel == null ? 43 : $contentmodel.hashCode());
		Object $newtimestamp = this.getNewtimestamp();
		result = result * PRIME + ($newtimestamp == null ? 43 : $newtimestamp.hashCode());
		Object $watchlistexpiry = this.getWatchlistexpiry();
		result = result * PRIME + ($watchlistexpiry == null ? 43 : $watchlistexpiry.hashCode());
		Object $tempusercreatedredirect = this.getTempusercreatedredirect();
		result =
				result * PRIME
						+ ($tempusercreatedredirect == null
								? 43
								: $tempusercreatedredirect.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "EditResponse(super="
				+ super.toString()
				+ ", result="
				+ this.getResult()
				+ ", page="
				+ this.getPage()
				+ ", contentmodel="
				+ this.getContentmodel()
				+ ", oldrevid="
				+ this.getOldrevid()
				+ ", newrevid="
				+ this.getNewrevid()
				+ ", newtimestamp="
				+ this.getNewtimestamp()
				+ ", watched="
				+ this.getWatched()
				+ ", watchlistexpiry="
				+ this.getWatchlistexpiry()
				+ ", isNew="
				+ this.getIsNew()
				+ ", nochange="
				+ this.getNochange()
				+ ", tempusercreated="
				+ this.getTempusercreated()
				+ ", tempusercreatedredirect="
				+ this.getTempusercreatedredirect()
				+ ")";
	}
}
