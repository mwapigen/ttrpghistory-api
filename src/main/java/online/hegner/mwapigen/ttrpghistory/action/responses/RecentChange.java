package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRef;

/**
 * One entry of {@code list=recentchanges}; see <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryRecentChanges.php">includes/Api/ApiQueryRecentChanges.php</a>.
 * The page reference may carry only an id, only a title, or both, depending on the requested {@code
 * rcprop} values.
 */
public class RecentChange extends AnyJson {
	@Nullable private String type;

	/** integer, not NS: log entries may refer to outdated namespaces */
	@Nullable private Integer ns;

	@JsonUnwrapped @Nullable private PageRef page;
	@Nullable private Long revid;

	@JsonProperty("old_revid")
	@Nullable
	private Long oldRevid;

	@Nullable private Long rcid;
	@Nullable private Instant timestamp;
	@Nullable private String user;
	@Nullable private Long userid;
	@Nullable private Boolean anon;
	@Nullable private Boolean temp;
	@Nullable private Boolean bot;
	@Nullable private Boolean minor;

	@JsonProperty("new")
	@Nullable
	private Boolean isNew;

	@Nullable private Boolean patrolled;
	@Nullable private Boolean unpatrolled;
	@Nullable private Boolean autopatrolled;
	@Nullable private Boolean redirect;
	@Nullable private Integer oldlen;
	@Nullable private Integer newlen;
	@Nullable private String comment;
	@Nullable private List<String> tags;
	@Nullable private String logtype;
	@Nullable private String logaction;
	@Nullable private Long logid;
	private LogEvent.@Nullable LogParams logparams;
	@Nullable private Boolean actionhidden;
	@Nullable private Boolean userhidden;
	@Nullable private Boolean commenthidden;

	@Nullable
	public String getType() {
		return this.type;
	}

	/** integer, not NS: log entries may refer to outdated namespaces */
	@Nullable
	public Integer getNs() {
		return this.ns;
	}

	@Nullable
	public PageRef getPage() {
		return this.page;
	}

	@Nullable
	public Long getRevid() {
		return this.revid;
	}

	@Nullable
	public Long getOldRevid() {
		return this.oldRevid;
	}

	@Nullable
	public Long getRcid() {
		return this.rcid;
	}

	@Nullable
	public Instant getTimestamp() {
		return this.timestamp;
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
	public Boolean getAnon() {
		return this.anon;
	}

	@Nullable
	public Boolean getTemp() {
		return this.temp;
	}

	@Nullable
	public Boolean getBot() {
		return this.bot;
	}

	@Nullable
	public Boolean getMinor() {
		return this.minor;
	}

	@Nullable
	public Boolean getIsNew() {
		return this.isNew;
	}

	@Nullable
	public Boolean getPatrolled() {
		return this.patrolled;
	}

	@Nullable
	public Boolean getUnpatrolled() {
		return this.unpatrolled;
	}

	@Nullable
	public Boolean getAutopatrolled() {
		return this.autopatrolled;
	}

	@Nullable
	public Boolean getRedirect() {
		return this.redirect;
	}

	@Nullable
	public Integer getOldlen() {
		return this.oldlen;
	}

	@Nullable
	public Integer getNewlen() {
		return this.newlen;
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
	public String getLogtype() {
		return this.logtype;
	}

	@Nullable
	public String getLogaction() {
		return this.logaction;
	}

	@Nullable
	public Long getLogid() {
		return this.logid;
	}

	public LogEvent.@Nullable LogParams getLogparams() {
		return this.logparams;
	}

	@Nullable
	public Boolean getActionhidden() {
		return this.actionhidden;
	}

	@Nullable
	public Boolean getUserhidden() {
		return this.userhidden;
	}

	@Nullable
	public Boolean getCommenthidden() {
		return this.commenthidden;
	}

	public void setType(@Nullable String type) {
		this.type = type;
	}

	/** integer, not NS: log entries may refer to outdated namespaces */
	public void setNs(@Nullable Integer ns) {
		this.ns = ns;
	}

	public void setPage(@Nullable PageRef page) {
		this.page = page;
	}

	public void setRevid(@Nullable Long revid) {
		this.revid = revid;
	}

	public void setOldRevid(@Nullable Long oldRevid) {
		this.oldRevid = oldRevid;
	}

	public void setRcid(@Nullable Long rcid) {
		this.rcid = rcid;
	}

	public void setTimestamp(@Nullable Instant timestamp) {
		this.timestamp = timestamp;
	}

	public void setUser(@Nullable String user) {
		this.user = user;
	}

	public void setUserid(@Nullable Long userid) {
		this.userid = userid;
	}

	public void setAnon(@Nullable Boolean anon) {
		this.anon = anon;
	}

	public void setTemp(@Nullable Boolean temp) {
		this.temp = temp;
	}

	public void setBot(@Nullable Boolean bot) {
		this.bot = bot;
	}

	public void setMinor(@Nullable Boolean minor) {
		this.minor = minor;
	}

	public void setIsNew(@Nullable Boolean isNew) {
		this.isNew = isNew;
	}

	public void setPatrolled(@Nullable Boolean patrolled) {
		this.patrolled = patrolled;
	}

	public void setUnpatrolled(@Nullable Boolean unpatrolled) {
		this.unpatrolled = unpatrolled;
	}

	public void setAutopatrolled(@Nullable Boolean autopatrolled) {
		this.autopatrolled = autopatrolled;
	}

	public void setRedirect(@Nullable Boolean redirect) {
		this.redirect = redirect;
	}

	public void setOldlen(@Nullable Integer oldlen) {
		this.oldlen = oldlen;
	}

	public void setNewlen(@Nullable Integer newlen) {
		this.newlen = newlen;
	}

	public void setComment(@Nullable String comment) {
		this.comment = comment;
	}

	public void setTags(@Nullable List<String> tags) {
		this.tags = tags;
	}

	public void setLogtype(@Nullable String logtype) {
		this.logtype = logtype;
	}

	public void setLogaction(@Nullable String logaction) {
		this.logaction = logaction;
	}

	public void setLogid(@Nullable Long logid) {
		this.logid = logid;
	}

	public void setLogparams(LogEvent.@Nullable LogParams logparams) {
		this.logparams = logparams;
	}

	public void setActionhidden(@Nullable Boolean actionhidden) {
		this.actionhidden = actionhidden;
	}

	public void setUserhidden(@Nullable Boolean userhidden) {
		this.userhidden = userhidden;
	}

	public void setCommenthidden(@Nullable Boolean commenthidden) {
		this.commenthidden = commenthidden;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof RecentChange)) return false;
		RecentChange other = (RecentChange) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$ns = this.getNs();
		Object other$ns = other.getNs();
		if (this$ns == null ? other$ns != null : !this$ns.equals(other$ns)) return false;
		Object this$revid = this.getRevid();
		Object other$revid = other.getRevid();
		if (this$revid == null ? other$revid != null : !this$revid.equals(other$revid))
			return false;
		Object this$oldRevid = this.getOldRevid();
		Object other$oldRevid = other.getOldRevid();
		if (this$oldRevid == null ? other$oldRevid != null : !this$oldRevid.equals(other$oldRevid))
			return false;
		Object this$rcid = this.getRcid();
		Object other$rcid = other.getRcid();
		if (this$rcid == null ? other$rcid != null : !this$rcid.equals(other$rcid)) return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$anon = this.getAnon();
		Object other$anon = other.getAnon();
		if (this$anon == null ? other$anon != null : !this$anon.equals(other$anon)) return false;
		Object this$temp = this.getTemp();
		Object other$temp = other.getTemp();
		if (this$temp == null ? other$temp != null : !this$temp.equals(other$temp)) return false;
		Object this$bot = this.getBot();
		Object other$bot = other.getBot();
		if (this$bot == null ? other$bot != null : !this$bot.equals(other$bot)) return false;
		Object this$minor = this.getMinor();
		Object other$minor = other.getMinor();
		if (this$minor == null ? other$minor != null : !this$minor.equals(other$minor))
			return false;
		Object this$isNew = this.getIsNew();
		Object other$isNew = other.getIsNew();
		if (this$isNew == null ? other$isNew != null : !this$isNew.equals(other$isNew))
			return false;
		Object this$patrolled = this.getPatrolled();
		Object other$patrolled = other.getPatrolled();
		if (this$patrolled == null
				? other$patrolled != null
				: !this$patrolled.equals(other$patrolled)) return false;
		Object this$unpatrolled = this.getUnpatrolled();
		Object other$unpatrolled = other.getUnpatrolled();
		if (this$unpatrolled == null
				? other$unpatrolled != null
				: !this$unpatrolled.equals(other$unpatrolled)) return false;
		Object this$autopatrolled = this.getAutopatrolled();
		Object other$autopatrolled = other.getAutopatrolled();
		if (this$autopatrolled == null
				? other$autopatrolled != null
				: !this$autopatrolled.equals(other$autopatrolled)) return false;
		Object this$redirect = this.getRedirect();
		Object other$redirect = other.getRedirect();
		if (this$redirect == null ? other$redirect != null : !this$redirect.equals(other$redirect))
			return false;
		Object this$oldlen = this.getOldlen();
		Object other$oldlen = other.getOldlen();
		if (this$oldlen == null ? other$oldlen != null : !this$oldlen.equals(other$oldlen))
			return false;
		Object this$newlen = this.getNewlen();
		Object other$newlen = other.getNewlen();
		if (this$newlen == null ? other$newlen != null : !this$newlen.equals(other$newlen))
			return false;
		Object this$logid = this.getLogid();
		Object other$logid = other.getLogid();
		if (this$logid == null ? other$logid != null : !this$logid.equals(other$logid))
			return false;
		Object this$actionhidden = this.getActionhidden();
		Object other$actionhidden = other.getActionhidden();
		if (this$actionhidden == null
				? other$actionhidden != null
				: !this$actionhidden.equals(other$actionhidden)) return false;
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
		Object this$type = this.getType();
		Object other$type = other.getType();
		if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$tags = this.getTags();
		Object other$tags = other.getTags();
		if (this$tags == null ? other$tags != null : !this$tags.equals(other$tags)) return false;
		Object this$logtype = this.getLogtype();
		Object other$logtype = other.getLogtype();
		if (this$logtype == null ? other$logtype != null : !this$logtype.equals(other$logtype))
			return false;
		Object this$logaction = this.getLogaction();
		Object other$logaction = other.getLogaction();
		if (this$logaction == null
				? other$logaction != null
				: !this$logaction.equals(other$logaction)) return false;
		Object this$logparams = this.getLogparams();
		Object other$logparams = other.getLogparams();
		if (this$logparams == null
				? other$logparams != null
				: !this$logparams.equals(other$logparams)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof RecentChange;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $ns = this.getNs();
		result = result * PRIME + ($ns == null ? 43 : $ns.hashCode());
		Object $revid = this.getRevid();
		result = result * PRIME + ($revid == null ? 43 : $revid.hashCode());
		Object $oldRevid = this.getOldRevid();
		result = result * PRIME + ($oldRevid == null ? 43 : $oldRevid.hashCode());
		Object $rcid = this.getRcid();
		result = result * PRIME + ($rcid == null ? 43 : $rcid.hashCode());
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $anon = this.getAnon();
		result = result * PRIME + ($anon == null ? 43 : $anon.hashCode());
		Object $temp = this.getTemp();
		result = result * PRIME + ($temp == null ? 43 : $temp.hashCode());
		Object $bot = this.getBot();
		result = result * PRIME + ($bot == null ? 43 : $bot.hashCode());
		Object $minor = this.getMinor();
		result = result * PRIME + ($minor == null ? 43 : $minor.hashCode());
		Object $isNew = this.getIsNew();
		result = result * PRIME + ($isNew == null ? 43 : $isNew.hashCode());
		Object $patrolled = this.getPatrolled();
		result = result * PRIME + ($patrolled == null ? 43 : $patrolled.hashCode());
		Object $unpatrolled = this.getUnpatrolled();
		result = result * PRIME + ($unpatrolled == null ? 43 : $unpatrolled.hashCode());
		Object $autopatrolled = this.getAutopatrolled();
		result = result * PRIME + ($autopatrolled == null ? 43 : $autopatrolled.hashCode());
		Object $redirect = this.getRedirect();
		result = result * PRIME + ($redirect == null ? 43 : $redirect.hashCode());
		Object $oldlen = this.getOldlen();
		result = result * PRIME + ($oldlen == null ? 43 : $oldlen.hashCode());
		Object $newlen = this.getNewlen();
		result = result * PRIME + ($newlen == null ? 43 : $newlen.hashCode());
		Object $logid = this.getLogid();
		result = result * PRIME + ($logid == null ? 43 : $logid.hashCode());
		Object $actionhidden = this.getActionhidden();
		result = result * PRIME + ($actionhidden == null ? 43 : $actionhidden.hashCode());
		Object $userhidden = this.getUserhidden();
		result = result * PRIME + ($userhidden == null ? 43 : $userhidden.hashCode());
		Object $commenthidden = this.getCommenthidden();
		result = result * PRIME + ($commenthidden == null ? 43 : $commenthidden.hashCode());
		Object $type = this.getType();
		result = result * PRIME + ($type == null ? 43 : $type.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $tags = this.getTags();
		result = result * PRIME + ($tags == null ? 43 : $tags.hashCode());
		Object $logtype = this.getLogtype();
		result = result * PRIME + ($logtype == null ? 43 : $logtype.hashCode());
		Object $logaction = this.getLogaction();
		result = result * PRIME + ($logaction == null ? 43 : $logaction.hashCode());
		Object $logparams = this.getLogparams();
		result = result * PRIME + ($logparams == null ? 43 : $logparams.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "RecentChange(super="
				+ super.toString()
				+ ", type="
				+ this.getType()
				+ ", ns="
				+ this.getNs()
				+ ", page="
				+ this.getPage()
				+ ", revid="
				+ this.getRevid()
				+ ", oldRevid="
				+ this.getOldRevid()
				+ ", rcid="
				+ this.getRcid()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", user="
				+ this.getUser()
				+ ", userid="
				+ this.getUserid()
				+ ", anon="
				+ this.getAnon()
				+ ", temp="
				+ this.getTemp()
				+ ", bot="
				+ this.getBot()
				+ ", minor="
				+ this.getMinor()
				+ ", isNew="
				+ this.getIsNew()
				+ ", patrolled="
				+ this.getPatrolled()
				+ ", unpatrolled="
				+ this.getUnpatrolled()
				+ ", autopatrolled="
				+ this.getAutopatrolled()
				+ ", redirect="
				+ this.getRedirect()
				+ ", oldlen="
				+ this.getOldlen()
				+ ", newlen="
				+ this.getNewlen()
				+ ", comment="
				+ this.getComment()
				+ ", tags="
				+ this.getTags()
				+ ", logtype="
				+ this.getLogtype()
				+ ", logaction="
				+ this.getLogaction()
				+ ", logid="
				+ this.getLogid()
				+ ", logparams="
				+ this.getLogparams()
				+ ", actionhidden="
				+ this.getActionhidden()
				+ ", userhidden="
				+ this.getUserhidden()
				+ ", commenthidden="
				+ this.getCommenthidden()
				+ ")";
	}
}
