package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Information about the latest revision to the file */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1Latest extends AnyJson {
	/** Last modified timestamp in ISO 8601 format */
	private Instant timestamp;

	/** Information about the user who uploaded the file */
	private User user;

	/** Last modified timestamp in ISO 8601 format */
	public Instant getTimestamp() {
		return this.timestamp;
	}

	/** Information about the user who uploaded the file */
	public User getUser() {
		return this.user;
	}

	/** Last modified timestamp in ISO 8601 format */
	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}

	/** Information about the user who uploaded the file */
	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof V1Latest)) return false;
		V1Latest other = (V1Latest) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof V1Latest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "V1Latest(super="
				+ super.toString()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", user="
				+ this.getUser()
				+ ")";
	}
}
