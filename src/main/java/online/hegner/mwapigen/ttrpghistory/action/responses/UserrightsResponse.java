package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Userrights">action=userrights</a>. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUserrights.php">includes/Api/ApiUserrights.php</a>.
 */
public class UserrightsResponse extends AnyJson implements ApiResponse {
	@Nullable private String user;
	@Nullable private Long userid;
	@Nullable private List<String> added;
	@Nullable private List<String> removed;
	@Nullable private Boolean watchuser;

	/** ISO-8601 timestamp or {@code "infinity"} */
	@Nullable private String watchlistexpiry;

	@Nullable
	public String getUser() {
		return this.user;
	}

	@Nullable
	public Long getUserid() {
		return this.userid;
	}

	@Nullable
	public List<String> getAdded() {
		return this.added;
	}

	@Nullable
	public List<String> getRemoved() {
		return this.removed;
	}

	@Nullable
	public Boolean getWatchuser() {
		return this.watchuser;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	@Nullable
	public String getWatchlistexpiry() {
		return this.watchlistexpiry;
	}

	public void setUser(@Nullable String user) {
		this.user = user;
	}

	public void setUserid(@Nullable Long userid) {
		this.userid = userid;
	}

	public void setAdded(@Nullable List<String> added) {
		this.added = added;
	}

	public void setRemoved(@Nullable List<String> removed) {
		this.removed = removed;
	}

	public void setWatchuser(@Nullable Boolean watchuser) {
		this.watchuser = watchuser;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	public void setWatchlistexpiry(@Nullable String watchlistexpiry) {
		this.watchlistexpiry = watchlistexpiry;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof UserrightsResponse)) return false;
		UserrightsResponse other = (UserrightsResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$watchuser = this.getWatchuser();
		Object other$watchuser = other.getWatchuser();
		if (this$watchuser == null
				? other$watchuser != null
				: !this$watchuser.equals(other$watchuser)) return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		Object this$added = this.getAdded();
		Object other$added = other.getAdded();
		if (this$added == null ? other$added != null : !this$added.equals(other$added))
			return false;
		Object this$removed = this.getRemoved();
		Object other$removed = other.getRemoved();
		if (this$removed == null ? other$removed != null : !this$removed.equals(other$removed))
			return false;
		Object this$watchlistexpiry = this.getWatchlistexpiry();
		Object other$watchlistexpiry = other.getWatchlistexpiry();
		if (this$watchlistexpiry == null
				? other$watchlistexpiry != null
				: !this$watchlistexpiry.equals(other$watchlistexpiry)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof UserrightsResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $watchuser = this.getWatchuser();
		result = result * PRIME + ($watchuser == null ? 43 : $watchuser.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		Object $added = this.getAdded();
		result = result * PRIME + ($added == null ? 43 : $added.hashCode());
		Object $removed = this.getRemoved();
		result = result * PRIME + ($removed == null ? 43 : $removed.hashCode());
		Object $watchlistexpiry = this.getWatchlistexpiry();
		result = result * PRIME + ($watchlistexpiry == null ? 43 : $watchlistexpiry.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "UserrightsResponse(super="
				+ super.toString()
				+ ", user="
				+ this.getUser()
				+ ", userid="
				+ this.getUserid()
				+ ", added="
				+ this.getAdded()
				+ ", removed="
				+ this.getRemoved()
				+ ", watchuser="
				+ this.getWatchuser()
				+ ", watchlistexpiry="
				+ this.getWatchlistexpiry()
				+ ")";
	}
}
