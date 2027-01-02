package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleHistoryResponseRevisionsItem extends AnyJson {
	/** The comment the author associated with the revision */
	private String comment;

	/** Change in size between this revision and the preceding one; null if not available */
	private Long delta;

	/** Unique revision identifier */
	private Long id;

	/** True if the edit is marked as minor */
	private Boolean minor;

	/** Size of the revision in bytes */
	private Long size;

	private Instant timestamp;

	/** Information about the user who made the revision */
	private User user;

	/** The comment the author associated with the revision */
	public String getComment() {
		return this.comment;
	}

	/** Change in size between this revision and the preceding one; null if not available */
	public Long getDelta() {
		return this.delta;
	}

	/** Unique revision identifier */
	public Long getId() {
		return this.id;
	}

	/** True if the edit is marked as minor */
	public Boolean getMinor() {
		return this.minor;
	}

	/** Size of the revision in bytes */
	public Long getSize() {
		return this.size;
	}

	public Instant getTimestamp() {
		return this.timestamp;
	}

	/** Information about the user who made the revision */
	public User getUser() {
		return this.user;
	}

	/** The comment the author associated with the revision */
	public void setComment(String comment) {
		this.comment = comment;
	}

	/** Change in size between this revision and the preceding one; null if not available */
	public void setDelta(Long delta) {
		this.delta = delta;
	}

	/** Unique revision identifier */
	public void setId(Long id) {
		this.id = id;
	}

	/** True if the edit is marked as minor */
	public void setMinor(Boolean minor) {
		this.minor = minor;
	}

	/** Size of the revision in bytes */
	public void setSize(Long size) {
		this.size = size;
	}

	public void setTimestamp(Instant timestamp) {
		this.timestamp = timestamp;
	}

	/** Information about the user who made the revision */
	public void setUser(User user) {
		this.user = user;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1PageTitleHistoryResponseRevisionsItem)) return false;
		GetV1PageTitleHistoryResponseRevisionsItem other =
				(GetV1PageTitleHistoryResponseRevisionsItem) o;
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
		return other instanceof GetV1PageTitleHistoryResponseRevisionsItem;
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
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1PageTitleHistoryResponseRevisionsItem(super="
				+ super.toString()
				+ ", comment="
				+ this.getComment()
				+ ", delta="
				+ this.getDelta()
				+ ", id="
				+ this.getId()
				+ ", minor="
				+ this.getMinor()
				+ ", size="
				+ this.getSize()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", user="
				+ this.getUser()
				+ ")";
	}
}
