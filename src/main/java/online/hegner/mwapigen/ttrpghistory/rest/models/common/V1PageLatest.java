package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Information about the latest revision */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1PageLatest extends AnyJson {
	/** Revision identifier for the latest revision */
	@Nullable private Long id;

	/** Timestamp of the latest revision */
	@Nullable private String timestamp;

	/** Revision identifier for the latest revision */
	@Nullable
	public Long getId() {
		return this.id;
	}

	/** Timestamp of the latest revision */
	@Nullable
	public String getTimestamp() {
		return this.timestamp;
	}

	/** Revision identifier for the latest revision */
	public void setId(@Nullable Long id) {
		this.id = id;
	}

	/** Timestamp of the latest revision */
	public void setTimestamp(@Nullable String timestamp) {
		this.timestamp = timestamp;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof V1PageLatest)) return false;
		V1PageLatest other = (V1PageLatest) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof V1PageLatest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "V1PageLatest(super="
				+ super.toString()
				+ ", id="
				+ this.getId()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ")";
	}
}
