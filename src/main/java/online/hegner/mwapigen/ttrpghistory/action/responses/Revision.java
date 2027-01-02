package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/**
 * One revision, from {@code prop=revisions} or {@code list=allrevisions}. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryRevisionsBase.php">includes/Api/ApiQueryRevisionsBase.php</a>.
 */
public class Revision extends AnyJson {
	@Nullable private Long revid;
	@Nullable private Long parentid;
	@Nullable private Boolean minor;
	@Nullable private Boolean anon;
	@Nullable private Boolean temp;
	@Nullable private Boolean suppressed;
	@Nullable private Boolean userhidden;
	@Nullable private Boolean commenthidden;
	@Nullable private Boolean texthidden;
	@Nullable private String user;
	@Nullable private Long userid;
	@Nullable private Instant timestamp;
	@Nullable private Integer size;
	@Nullable private String sha1;
	@Nullable private String contentmodel;
	@Nullable private String comment;
	@Nullable private List<String> tags;
	@Nullable private List<String> roles;
	@Nullable private Map<String, Slot> slots;

	/** deprecated pre-MCR content fields, still returned by some installs */
	@Nullable private String content;

	@Nullable private String contentformat;

	/** One revision content slot. */
	public static class Slot extends AnyJson {
		@Nullable private String contentmodel;
		@Nullable private String contentformat;
		@Nullable private String content;
		@Nullable private Boolean missing;
		@Nullable private Boolean badcontentformat;

		@Nullable
		public String getContentmodel() {
			return this.contentmodel;
		}

		@Nullable
		public String getContentformat() {
			return this.contentformat;
		}

		@Nullable
		public String getContent() {
			return this.content;
		}

		@Nullable
		public Boolean getMissing() {
			return this.missing;
		}

		@Nullable
		public Boolean getBadcontentformat() {
			return this.badcontentformat;
		}

		public void setContentmodel(@Nullable String contentmodel) {
			this.contentmodel = contentmodel;
		}

		public void setContentformat(@Nullable String contentformat) {
			this.contentformat = contentformat;
		}

		public void setContent(@Nullable String content) {
			this.content = content;
		}

		public void setMissing(@Nullable Boolean missing) {
			this.missing = missing;
		}

		public void setBadcontentformat(@Nullable Boolean badcontentformat) {
			this.badcontentformat = badcontentformat;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof Revision.Slot)) return false;
			Revision.Slot other = (Revision.Slot) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$missing = this.getMissing();
			Object other$missing = other.getMissing();
			if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
				return false;
			Object this$badcontentformat = this.getBadcontentformat();
			Object other$badcontentformat = other.getBadcontentformat();
			if (this$badcontentformat == null
					? other$badcontentformat != null
					: !this$badcontentformat.equals(other$badcontentformat)) return false;
			Object this$contentmodel = this.getContentmodel();
			Object other$contentmodel = other.getContentmodel();
			if (this$contentmodel == null
					? other$contentmodel != null
					: !this$contentmodel.equals(other$contentmodel)) return false;
			Object this$contentformat = this.getContentformat();
			Object other$contentformat = other.getContentformat();
			if (this$contentformat == null
					? other$contentformat != null
					: !this$contentformat.equals(other$contentformat)) return false;
			Object this$content = this.getContent();
			Object other$content = other.getContent();
			if (this$content == null ? other$content != null : !this$content.equals(other$content))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof Revision.Slot;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $missing = this.getMissing();
			result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
			Object $badcontentformat = this.getBadcontentformat();
			result =
					result * PRIME
							+ ($badcontentformat == null ? 43 : $badcontentformat.hashCode());
			Object $contentmodel = this.getContentmodel();
			result = result * PRIME + ($contentmodel == null ? 43 : $contentmodel.hashCode());
			Object $contentformat = this.getContentformat();
			result = result * PRIME + ($contentformat == null ? 43 : $contentformat.hashCode());
			Object $content = this.getContent();
			result = result * PRIME + ($content == null ? 43 : $content.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "Revision.Slot(super="
					+ super.toString()
					+ ", contentmodel="
					+ this.getContentmodel()
					+ ", contentformat="
					+ this.getContentformat()
					+ ", content="
					+ this.getContent()
					+ ", missing="
					+ this.getMissing()
					+ ", badcontentformat="
					+ this.getBadcontentformat()
					+ ")";
		}
	}

	@Nullable
	public Long getRevid() {
		return this.revid;
	}

	@Nullable
	public Long getParentid() {
		return this.parentid;
	}

	@Nullable
	public Boolean getMinor() {
		return this.minor;
	}

	@Nullable
	public Boolean getAnon() {
		return this.anon;
	}

	@Nullable
	public Boolean getTemp() {
		return this.temp;
	}

	@Nullable
	public Boolean getSuppressed() {
		return this.suppressed;
	}

	@Nullable
	public Boolean getUserhidden() {
		return this.userhidden;
	}

	@Nullable
	public Boolean getCommenthidden() {
		return this.commenthidden;
	}

	@Nullable
	public Boolean getTexthidden() {
		return this.texthidden;
	}

	@Nullable
	public String getUser() {
		return this.user;
	}

	@Nullable
	public Long getUserid() {
		return this.userid;
	}

	@Nullable
	public Instant getTimestamp() {
		return this.timestamp;
	}

	@Nullable
	public Integer getSize() {
		return this.size;
	}

	@Nullable
	public String getSha1() {
		return this.sha1;
	}

	@Nullable
	public String getContentmodel() {
		return this.contentmodel;
	}

	@Nullable
	public String getComment() {
		return this.comment;
	}

	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	@Nullable
	public List<String> getRoles() {
		return this.roles;
	}

	@Nullable
	public Map<String, Slot> getSlots() {
		return this.slots;
	}

	/** deprecated pre-MCR content fields, still returned by some installs */
	@Nullable
	public String getContent() {
		return this.content;
	}

	@Nullable
	public String getContentformat() {
		return this.contentformat;
	}

	public void setRevid(@Nullable Long revid) {
		this.revid = revid;
	}

	public void setParentid(@Nullable Long parentid) {
		this.parentid = parentid;
	}

	public void setMinor(@Nullable Boolean minor) {
		this.minor = minor;
	}

	public void setAnon(@Nullable Boolean anon) {
		this.anon = anon;
	}

	public void setTemp(@Nullable Boolean temp) {
		this.temp = temp;
	}

	public void setSuppressed(@Nullable Boolean suppressed) {
		this.suppressed = suppressed;
	}

	public void setUserhidden(@Nullable Boolean userhidden) {
		this.userhidden = userhidden;
	}

	public void setCommenthidden(@Nullable Boolean commenthidden) {
		this.commenthidden = commenthidden;
	}

	public void setTexthidden(@Nullable Boolean texthidden) {
		this.texthidden = texthidden;
	}

	public void setUser(@Nullable String user) {
		this.user = user;
	}

	public void setUserid(@Nullable Long userid) {
		this.userid = userid;
	}

	public void setTimestamp(@Nullable Instant timestamp) {
		this.timestamp = timestamp;
	}

	public void setSize(@Nullable Integer size) {
		this.size = size;
	}

	public void setSha1(@Nullable String sha1) {
		this.sha1 = sha1;
	}

	public void setContentmodel(@Nullable String contentmodel) {
		this.contentmodel = contentmodel;
	}

	public void setComment(@Nullable String comment) {
		this.comment = comment;
	}

	public void setTags(@Nullable List<String> tags) {
		this.tags = tags;
	}

	public void setRoles(@Nullable List<String> roles) {
		this.roles = roles;
	}

	public void setSlots(@Nullable Map<String, Slot> slots) {
		this.slots = slots;
	}

	/** deprecated pre-MCR content fields, still returned by some installs */
	public void setContent(@Nullable String content) {
		this.content = content;
	}

	public void setContentformat(@Nullable String contentformat) {
		this.contentformat = contentformat;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Revision)) return false;
		Revision other = (Revision) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$revid = this.getRevid();
		Object other$revid = other.getRevid();
		if (this$revid == null ? other$revid != null : !this$revid.equals(other$revid))
			return false;
		Object this$parentid = this.getParentid();
		Object other$parentid = other.getParentid();
		if (this$parentid == null ? other$parentid != null : !this$parentid.equals(other$parentid))
			return false;
		Object this$minor = this.getMinor();
		Object other$minor = other.getMinor();
		if (this$minor == null ? other$minor != null : !this$minor.equals(other$minor))
			return false;
		Object this$anon = this.getAnon();
		Object other$anon = other.getAnon();
		if (this$anon == null ? other$anon != null : !this$anon.equals(other$anon)) return false;
		Object this$temp = this.getTemp();
		Object other$temp = other.getTemp();
		if (this$temp == null ? other$temp != null : !this$temp.equals(other$temp)) return false;
		Object this$suppressed = this.getSuppressed();
		Object other$suppressed = other.getSuppressed();
		if (this$suppressed == null
				? other$suppressed != null
				: !this$suppressed.equals(other$suppressed)) return false;
		Object this$userhidden = this.getUserhidden();
		Object other$userhidden = other.getUserhidden();
		if (this$userhidden == null
				? other$userhidden != null
				: !this$userhidden.equals(other$userhidden)) return false;
		Object this$commenthidden = this.getCommenthidden();
		Object other$commenthidden = other.getCommenthidden();
		if (this$commenthidden == null
				? other$commenthidden != null
				: !this$commenthidden.equals(other$commenthidden)) return false;
		Object this$texthidden = this.getTexthidden();
		Object other$texthidden = other.getTexthidden();
		if (this$texthidden == null
				? other$texthidden != null
				: !this$texthidden.equals(other$texthidden)) return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$size = this.getSize();
		Object other$size = other.getSize();
		if (this$size == null ? other$size != null : !this$size.equals(other$size)) return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$sha1 = this.getSha1();
		Object other$sha1 = other.getSha1();
		if (this$sha1 == null ? other$sha1 != null : !this$sha1.equals(other$sha1)) return false;
		Object this$contentmodel = this.getContentmodel();
		Object other$contentmodel = other.getContentmodel();
		if (this$contentmodel == null
				? other$contentmodel != null
				: !this$contentmodel.equals(other$contentmodel)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$tags = this.getTags();
		Object other$tags = other.getTags();
		if (this$tags == null ? other$tags != null : !this$tags.equals(other$tags)) return false;
		Object this$roles = this.getRoles();
		Object other$roles = other.getRoles();
		if (this$roles == null ? other$roles != null : !this$roles.equals(other$roles))
			return false;
		Object this$slots = this.getSlots();
		Object other$slots = other.getSlots();
		if (this$slots == null ? other$slots != null : !this$slots.equals(other$slots))
			return false;
		Object this$content = this.getContent();
		Object other$content = other.getContent();
		if (this$content == null ? other$content != null : !this$content.equals(other$content))
			return false;
		Object this$contentformat = this.getContentformat();
		Object other$contentformat = other.getContentformat();
		if (this$contentformat == null
				? other$contentformat != null
				: !this$contentformat.equals(other$contentformat)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Revision;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $revid = this.getRevid();
		result = result * PRIME + ($revid == null ? 43 : $revid.hashCode());
		Object $parentid = this.getParentid();
		result = result * PRIME + ($parentid == null ? 43 : $parentid.hashCode());
		Object $minor = this.getMinor();
		result = result * PRIME + ($minor == null ? 43 : $minor.hashCode());
		Object $anon = this.getAnon();
		result = result * PRIME + ($anon == null ? 43 : $anon.hashCode());
		Object $temp = this.getTemp();
		result = result * PRIME + ($temp == null ? 43 : $temp.hashCode());
		Object $suppressed = this.getSuppressed();
		result = result * PRIME + ($suppressed == null ? 43 : $suppressed.hashCode());
		Object $userhidden = this.getUserhidden();
		result = result * PRIME + ($userhidden == null ? 43 : $userhidden.hashCode());
		Object $commenthidden = this.getCommenthidden();
		result = result * PRIME + ($commenthidden == null ? 43 : $commenthidden.hashCode());
		Object $texthidden = this.getTexthidden();
		result = result * PRIME + ($texthidden == null ? 43 : $texthidden.hashCode());
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $size = this.getSize();
		result = result * PRIME + ($size == null ? 43 : $size.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $sha1 = this.getSha1();
		result = result * PRIME + ($sha1 == null ? 43 : $sha1.hashCode());
		Object $contentmodel = this.getContentmodel();
		result = result * PRIME + ($contentmodel == null ? 43 : $contentmodel.hashCode());
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $tags = this.getTags();
		result = result * PRIME + ($tags == null ? 43 : $tags.hashCode());
		Object $roles = this.getRoles();
		result = result * PRIME + ($roles == null ? 43 : $roles.hashCode());
		Object $slots = this.getSlots();
		result = result * PRIME + ($slots == null ? 43 : $slots.hashCode());
		Object $content = this.getContent();
		result = result * PRIME + ($content == null ? 43 : $content.hashCode());
		Object $contentformat = this.getContentformat();
		result = result * PRIME + ($contentformat == null ? 43 : $contentformat.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Revision(super="
				+ super.toString()
				+ ", revid="
				+ this.getRevid()
				+ ", parentid="
				+ this.getParentid()
				+ ", minor="
				+ this.getMinor()
				+ ", anon="
				+ this.getAnon()
				+ ", temp="
				+ this.getTemp()
				+ ", suppressed="
				+ this.getSuppressed()
				+ ", userhidden="
				+ this.getUserhidden()
				+ ", commenthidden="
				+ this.getCommenthidden()
				+ ", texthidden="
				+ this.getTexthidden()
				+ ", user="
				+ this.getUser()
				+ ", userid="
				+ this.getUserid()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", size="
				+ this.getSize()
				+ ", sha1="
				+ this.getSha1()
				+ ", contentmodel="
				+ this.getContentmodel()
				+ ", comment="
				+ this.getComment()
				+ ", tags="
				+ this.getTags()
				+ ", roles="
				+ this.getRoles()
				+ ", slots="
				+ this.getSlots()
				+ ", content="
				+ this.getContent()
				+ ", contentformat="
				+ this.getContentformat()
				+ ")";
	}
}
