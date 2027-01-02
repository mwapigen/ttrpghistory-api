package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/**
 * One entry of {@code list=logevents}; see <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryLogEvents.php">includes/Api/ApiQueryLogEvents.php</a>.
 * The page reference may carry only an id, only a title, or both.
 */
public class LogEvent extends AnyJson {
	/** integer, not NS: log entries may refer to outdated namespaces */
	@Nullable private Integer ns;

	@Nullable private Long logid;
	@JsonUnwrapped @Nullable private PageRef page;
	@Nullable private PageId logpage;
	@Nullable private Long revid;
	@Nullable private LogParams params;
	@Nullable private String type;
	@Nullable private String action;
	@Nullable private String user;
	@Nullable private Long userid;
	@Nullable private Instant timestamp;
	@Nullable private String comment;
	@Nullable private Boolean anon;
	@Nullable private Boolean deleted;
	@Nullable private Boolean suppressed;
	@Nullable private Boolean actionhidden;
	@Nullable private Boolean userhidden;
	@Nullable private Boolean commenthidden;
	@Nullable private List<String> tags;

	/**
	 * Log-type-specific parameters as formatted for the API by MediaWiki's {@code
	 * LogFormatter::formatParametersForApi()}. Common fields are typed; unknown keys remain
	 * available through {@link AnyJson#get(String)}.
	 */
	public static class LogParams extends AnyJson {
		/** user id, e.g. for newusers/create */
		@Nullable private Long userid;

		/** move target namespace */
		@JsonProperty("target_ns")
		@Nullable
		private Integer targetNs;

		/** move target title */
		@JsonProperty("target_title")
		@Nullable
		private PageTitle targetTitle;

		/** whether a move left no redirect */
		@Nullable private Boolean suppressredirect;

		/** legacy alias used by older move log entries */
		@Nullable private Boolean suppressedredirect;

		/** block duration, e.g. {@code "3 days"} or {@code "infinity"} */
		@Nullable private String duration;

		/** localized block duration string */
		@JsonProperty("duration-l10n")
		@Nullable
		private String durationL10n;

		/** block expiry, when not indefinite */
		@Nullable private Instant expiry;

		/** block flags, e.g. {@code anononly}, {@code nocreate} */
		@Nullable private List<String> flags;

		/** whether a block is sitewide (as opposed to partial) */
		@Nullable private Boolean sitewide;

		/** number of targets affected by a block */
		@Nullable private Long finalTargetCount;

		/** partial block restrictions */
		@Nullable private Restrictions restrictions;

		/** user groups before a rights change */
		@Nullable private List<String> oldgroups;

		/** user groups after a rights change */
		@Nullable private List<String> newgroups;

		/** metadata for groups before a rights change */
		@Nullable private List<GroupMetadata> oldmetadata;

		/** metadata for groups after a rights change */
		@Nullable private List<GroupMetadata> newmetadata;

		/** patrol log current revision id */
		@Nullable private Long cur;

		/** patrol log previous revision id */
		@Nullable private Long prev;

		/** whether a patrol was automatic */
		@Nullable private Boolean auto;

		/** deleted revision/log ids */
		@Nullable private List<Long> ids;

		/** delete log entry type */
		@Nullable private String type;

		/** partial block restrictions */
		public static class Restrictions extends AnyJson {
			@Nullable private List<RestrictionPage> pages;
			@Nullable private List<Integer> namespaces;
			@Nullable private List<String> actions;

			@Nullable
			public List<RestrictionPage> getPages() {
				return this.pages;
			}

			@Nullable
			public List<Integer> getNamespaces() {
				return this.namespaces;
			}

			@Nullable
			public List<String> getActions() {
				return this.actions;
			}

			public void setPages(@Nullable List<RestrictionPage> pages) {
				this.pages = pages;
			}

			public void setNamespaces(@Nullable List<Integer> namespaces) {
				this.namespaces = namespaces;
			}

			public void setActions(@Nullable List<String> actions) {
				this.actions = actions;
			}

			@Override
			public boolean equals(Object o) {
				if (o == this) return true;
				if (!(o instanceof LogEvent.LogParams.Restrictions)) return false;
				LogEvent.LogParams.Restrictions other = (LogEvent.LogParams.Restrictions) o;
				if (!other.canEqual((Object) this)) return false;
				if (!super.equals(o)) return false;
				Object this$pages = this.getPages();
				Object other$pages = other.getPages();
				if (this$pages == null ? other$pages != null : !this$pages.equals(other$pages))
					return false;
				Object this$namespaces = this.getNamespaces();
				Object other$namespaces = other.getNamespaces();
				if (this$namespaces == null
						? other$namespaces != null
						: !this$namespaces.equals(other$namespaces)) return false;
				Object this$actions = this.getActions();
				Object other$actions = other.getActions();
				if (this$actions == null
						? other$actions != null
						: !this$actions.equals(other$actions)) return false;
				return true;
			}

			protected boolean canEqual(Object other) {
				return other instanceof LogEvent.LogParams.Restrictions;
			}

			@Override
			public int hashCode() {
				int PRIME = 59;
				int result = super.hashCode();
				Object $pages = this.getPages();
				result = result * PRIME + ($pages == null ? 43 : $pages.hashCode());
				Object $namespaces = this.getNamespaces();
				result = result * PRIME + ($namespaces == null ? 43 : $namespaces.hashCode());
				Object $actions = this.getActions();
				result = result * PRIME + ($actions == null ? 43 : $actions.hashCode());
				return result;
			}

			@Override
			public String toString() {
				return "LogEvent.LogParams.Restrictions(super="
						+ super.toString()
						+ ", pages="
						+ this.getPages()
						+ ", namespaces="
						+ this.getNamespaces()
						+ ", actions="
						+ this.getActions()
						+ ")";
			}
		}

		/** one page entry in partial block restrictions */
		public static class RestrictionPage extends AnyJson {
			@JsonProperty("page_ns")
			@Nullable
			private Integer pageNs;

			@JsonProperty("page_title")
			@Nullable
			private PageTitle pageTitle;

			@Nullable
			public Integer getPageNs() {
				return this.pageNs;
			}

			@Nullable
			public PageTitle getPageTitle() {
				return this.pageTitle;
			}

			public void setPageNs(@Nullable Integer pageNs) {
				this.pageNs = pageNs;
			}

			public void setPageTitle(@Nullable PageTitle pageTitle) {
				this.pageTitle = pageTitle;
			}

			@Override
			public boolean equals(Object o) {
				if (o == this) return true;
				if (!(o instanceof LogEvent.LogParams.RestrictionPage)) return false;
				LogEvent.LogParams.RestrictionPage other = (LogEvent.LogParams.RestrictionPage) o;
				if (!other.canEqual((Object) this)) return false;
				if (!super.equals(o)) return false;
				Object this$pageNs = this.getPageNs();
				Object other$pageNs = other.getPageNs();
				if (this$pageNs == null ? other$pageNs != null : !this$pageNs.equals(other$pageNs))
					return false;
				Object this$pageTitle = this.getPageTitle();
				Object other$pageTitle = other.getPageTitle();
				if (this$pageTitle == null
						? other$pageTitle != null
						: !this$pageTitle.equals(other$pageTitle)) return false;
				return true;
			}

			protected boolean canEqual(Object other) {
				return other instanceof LogEvent.LogParams.RestrictionPage;
			}

			@Override
			public int hashCode() {
				int PRIME = 59;
				int result = super.hashCode();
				Object $pageNs = this.getPageNs();
				result = result * PRIME + ($pageNs == null ? 43 : $pageNs.hashCode());
				Object $pageTitle = this.getPageTitle();
				result = result * PRIME + ($pageTitle == null ? 43 : $pageTitle.hashCode());
				return result;
			}

			@Override
			public String toString() {
				return "LogEvent.LogParams.RestrictionPage(super="
						+ super.toString()
						+ ", pageNs="
						+ this.getPageNs()
						+ ", pageTitle="
						+ this.getPageTitle()
						+ ")";
			}
		}

		/** expiry metadata for one changed user group */
		public static class GroupMetadata extends AnyJson {
			@Nullable private String group;
			@Nullable private String expiry;

			@Nullable
			public String getGroup() {
				return this.group;
			}

			@Nullable
			public String getExpiry() {
				return this.expiry;
			}

			public void setGroup(@Nullable String group) {
				this.group = group;
			}

			public void setExpiry(@Nullable String expiry) {
				this.expiry = expiry;
			}

			@Override
			public boolean equals(Object o) {
				if (o == this) return true;
				if (!(o instanceof LogEvent.LogParams.GroupMetadata)) return false;
				LogEvent.LogParams.GroupMetadata other = (LogEvent.LogParams.GroupMetadata) o;
				if (!other.canEqual((Object) this)) return false;
				if (!super.equals(o)) return false;
				Object this$group = this.getGroup();
				Object other$group = other.getGroup();
				if (this$group == null ? other$group != null : !this$group.equals(other$group))
					return false;
				Object this$expiry = this.getExpiry();
				Object other$expiry = other.getExpiry();
				if (this$expiry == null ? other$expiry != null : !this$expiry.equals(other$expiry))
					return false;
				return true;
			}

			protected boolean canEqual(Object other) {
				return other instanceof LogEvent.LogParams.GroupMetadata;
			}

			@Override
			public int hashCode() {
				int PRIME = 59;
				int result = super.hashCode();
				Object $group = this.getGroup();
				result = result * PRIME + ($group == null ? 43 : $group.hashCode());
				Object $expiry = this.getExpiry();
				result = result * PRIME + ($expiry == null ? 43 : $expiry.hashCode());
				return result;
			}

			@Override
			public String toString() {
				return "LogEvent.LogParams.GroupMetadata(super="
						+ super.toString()
						+ ", group="
						+ this.getGroup()
						+ ", expiry="
						+ this.getExpiry()
						+ ")";
			}
		}

		/** user id, e.g. for newusers/create */
		@Nullable
		public Long getUserid() {
			return this.userid;
		}

		/** move target namespace */
		@Nullable
		public Integer getTargetNs() {
			return this.targetNs;
		}

		/** move target title */
		@Nullable
		public PageTitle getTargetTitle() {
			return this.targetTitle;
		}

		/** whether a move left no redirect */
		@Nullable
		public Boolean getSuppressredirect() {
			return this.suppressredirect;
		}

		/** legacy alias used by older move log entries */
		@Nullable
		public Boolean getSuppressedredirect() {
			return this.suppressedredirect;
		}

		/** block duration, e.g. {@code "3 days"} or {@code "infinity"} */
		@Nullable
		public String getDuration() {
			return this.duration;
		}

		/** localized block duration string */
		@Nullable
		public String getDurationL10n() {
			return this.durationL10n;
		}

		/** block expiry, when not indefinite */
		@Nullable
		public Instant getExpiry() {
			return this.expiry;
		}

		/** block flags, e.g. {@code anononly}, {@code nocreate} */
		@Nullable
		public List<String> getFlags() {
			return this.flags;
		}

		/** whether a block is sitewide (as opposed to partial) */
		@Nullable
		public Boolean getSitewide() {
			return this.sitewide;
		}

		/** number of targets affected by a block */
		@Nullable
		public Long getFinalTargetCount() {
			return this.finalTargetCount;
		}

		/** partial block restrictions */
		@Nullable
		public Restrictions getRestrictions() {
			return this.restrictions;
		}

		/** user groups before a rights change */
		@Nullable
		public List<String> getOldgroups() {
			return this.oldgroups;
		}

		/** user groups after a rights change */
		@Nullable
		public List<String> getNewgroups() {
			return this.newgroups;
		}

		/** metadata for groups before a rights change */
		@Nullable
		public List<GroupMetadata> getOldmetadata() {
			return this.oldmetadata;
		}

		/** metadata for groups after a rights change */
		@Nullable
		public List<GroupMetadata> getNewmetadata() {
			return this.newmetadata;
		}

		/** patrol log current revision id */
		@Nullable
		public Long getCur() {
			return this.cur;
		}

		/** patrol log previous revision id */
		@Nullable
		public Long getPrev() {
			return this.prev;
		}

		/** whether a patrol was automatic */
		@Nullable
		public Boolean getAuto() {
			return this.auto;
		}

		/** deleted revision/log ids */
		@Nullable
		public List<Long> getIds() {
			return this.ids;
		}

		/** delete log entry type */
		@Nullable
		public String getType() {
			return this.type;
		}

		/** user id, e.g. for newusers/create */
		public void setUserid(@Nullable Long userid) {
			this.userid = userid;
		}

		/** move target namespace */
		public void setTargetNs(@Nullable Integer targetNs) {
			this.targetNs = targetNs;
		}

		/** move target title */
		public void setTargetTitle(@Nullable PageTitle targetTitle) {
			this.targetTitle = targetTitle;
		}

		/** whether a move left no redirect */
		public void setSuppressredirect(@Nullable Boolean suppressredirect) {
			this.suppressredirect = suppressredirect;
		}

		/** legacy alias used by older move log entries */
		public void setSuppressedredirect(@Nullable Boolean suppressedredirect) {
			this.suppressedredirect = suppressedredirect;
		}

		/** block duration, e.g. {@code "3 days"} or {@code "infinity"} */
		public void setDuration(@Nullable String duration) {
			this.duration = duration;
		}

		/** localized block duration string */
		public void setDurationL10n(@Nullable String durationL10n) {
			this.durationL10n = durationL10n;
		}

		/** block expiry, when not indefinite */
		public void setExpiry(@Nullable Instant expiry) {
			this.expiry = expiry;
		}

		/** block flags, e.g. {@code anononly}, {@code nocreate} */
		public void setFlags(@Nullable List<String> flags) {
			this.flags = flags;
		}

		/** whether a block is sitewide (as opposed to partial) */
		public void setSitewide(@Nullable Boolean sitewide) {
			this.sitewide = sitewide;
		}

		/** number of targets affected by a block */
		public void setFinalTargetCount(@Nullable Long finalTargetCount) {
			this.finalTargetCount = finalTargetCount;
		}

		/** partial block restrictions */
		public void setRestrictions(@Nullable Restrictions restrictions) {
			this.restrictions = restrictions;
		}

		/** user groups before a rights change */
		public void setOldgroups(@Nullable List<String> oldgroups) {
			this.oldgroups = oldgroups;
		}

		/** user groups after a rights change */
		public void setNewgroups(@Nullable List<String> newgroups) {
			this.newgroups = newgroups;
		}

		/** metadata for groups before a rights change */
		public void setOldmetadata(@Nullable List<GroupMetadata> oldmetadata) {
			this.oldmetadata = oldmetadata;
		}

		/** metadata for groups after a rights change */
		public void setNewmetadata(@Nullable List<GroupMetadata> newmetadata) {
			this.newmetadata = newmetadata;
		}

		/** patrol log current revision id */
		public void setCur(@Nullable Long cur) {
			this.cur = cur;
		}

		/** patrol log previous revision id */
		public void setPrev(@Nullable Long prev) {
			this.prev = prev;
		}

		/** whether a patrol was automatic */
		public void setAuto(@Nullable Boolean auto) {
			this.auto = auto;
		}

		/** deleted revision/log ids */
		public void setIds(@Nullable List<Long> ids) {
			this.ids = ids;
		}

		/** delete log entry type */
		public void setType(@Nullable String type) {
			this.type = type;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof LogEvent.LogParams)) return false;
			LogEvent.LogParams other = (LogEvent.LogParams) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$userid = this.getUserid();
			Object other$userid = other.getUserid();
			if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
				return false;
			Object this$targetNs = this.getTargetNs();
			Object other$targetNs = other.getTargetNs();
			if (this$targetNs == null
					? other$targetNs != null
					: !this$targetNs.equals(other$targetNs)) return false;
			Object this$suppressredirect = this.getSuppressredirect();
			Object other$suppressredirect = other.getSuppressredirect();
			if (this$suppressredirect == null
					? other$suppressredirect != null
					: !this$suppressredirect.equals(other$suppressredirect)) return false;
			Object this$suppressedredirect = this.getSuppressedredirect();
			Object other$suppressedredirect = other.getSuppressedredirect();
			if (this$suppressedredirect == null
					? other$suppressedredirect != null
					: !this$suppressedredirect.equals(other$suppressedredirect)) return false;
			Object this$sitewide = this.getSitewide();
			Object other$sitewide = other.getSitewide();
			if (this$sitewide == null
					? other$sitewide != null
					: !this$sitewide.equals(other$sitewide)) return false;
			Object this$finalTargetCount = this.getFinalTargetCount();
			Object other$finalTargetCount = other.getFinalTargetCount();
			if (this$finalTargetCount == null
					? other$finalTargetCount != null
					: !this$finalTargetCount.equals(other$finalTargetCount)) return false;
			Object this$cur = this.getCur();
			Object other$cur = other.getCur();
			if (this$cur == null ? other$cur != null : !this$cur.equals(other$cur)) return false;
			Object this$prev = this.getPrev();
			Object other$prev = other.getPrev();
			if (this$prev == null ? other$prev != null : !this$prev.equals(other$prev))
				return false;
			Object this$auto = this.getAuto();
			Object other$auto = other.getAuto();
			if (this$auto == null ? other$auto != null : !this$auto.equals(other$auto))
				return false;
			Object this$targetTitle = this.getTargetTitle();
			Object other$targetTitle = other.getTargetTitle();
			if (this$targetTitle == null
					? other$targetTitle != null
					: !this$targetTitle.equals(other$targetTitle)) return false;
			Object this$duration = this.getDuration();
			Object other$duration = other.getDuration();
			if (this$duration == null
					? other$duration != null
					: !this$duration.equals(other$duration)) return false;
			Object this$durationL10n = this.getDurationL10n();
			Object other$durationL10n = other.getDurationL10n();
			if (this$durationL10n == null
					? other$durationL10n != null
					: !this$durationL10n.equals(other$durationL10n)) return false;
			Object this$expiry = this.getExpiry();
			Object other$expiry = other.getExpiry();
			if (this$expiry == null ? other$expiry != null : !this$expiry.equals(other$expiry))
				return false;
			Object this$flags = this.getFlags();
			Object other$flags = other.getFlags();
			if (this$flags == null ? other$flags != null : !this$flags.equals(other$flags))
				return false;
			Object this$restrictions = this.getRestrictions();
			Object other$restrictions = other.getRestrictions();
			if (this$restrictions == null
					? other$restrictions != null
					: !this$restrictions.equals(other$restrictions)) return false;
			Object this$oldgroups = this.getOldgroups();
			Object other$oldgroups = other.getOldgroups();
			if (this$oldgroups == null
					? other$oldgroups != null
					: !this$oldgroups.equals(other$oldgroups)) return false;
			Object this$newgroups = this.getNewgroups();
			Object other$newgroups = other.getNewgroups();
			if (this$newgroups == null
					? other$newgroups != null
					: !this$newgroups.equals(other$newgroups)) return false;
			Object this$oldmetadata = this.getOldmetadata();
			Object other$oldmetadata = other.getOldmetadata();
			if (this$oldmetadata == null
					? other$oldmetadata != null
					: !this$oldmetadata.equals(other$oldmetadata)) return false;
			Object this$newmetadata = this.getNewmetadata();
			Object other$newmetadata = other.getNewmetadata();
			if (this$newmetadata == null
					? other$newmetadata != null
					: !this$newmetadata.equals(other$newmetadata)) return false;
			Object this$ids = this.getIds();
			Object other$ids = other.getIds();
			if (this$ids == null ? other$ids != null : !this$ids.equals(other$ids)) return false;
			Object this$type = this.getType();
			Object other$type = other.getType();
			if (this$type == null ? other$type != null : !this$type.equals(other$type))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof LogEvent.LogParams;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $userid = this.getUserid();
			result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
			Object $targetNs = this.getTargetNs();
			result = result * PRIME + ($targetNs == null ? 43 : $targetNs.hashCode());
			Object $suppressredirect = this.getSuppressredirect();
			result =
					result * PRIME
							+ ($suppressredirect == null ? 43 : $suppressredirect.hashCode());
			Object $suppressedredirect = this.getSuppressedredirect();
			result =
					result * PRIME
							+ ($suppressedredirect == null ? 43 : $suppressedredirect.hashCode());
			Object $sitewide = this.getSitewide();
			result = result * PRIME + ($sitewide == null ? 43 : $sitewide.hashCode());
			Object $finalTargetCount = this.getFinalTargetCount();
			result =
					result * PRIME
							+ ($finalTargetCount == null ? 43 : $finalTargetCount.hashCode());
			Object $cur = this.getCur();
			result = result * PRIME + ($cur == null ? 43 : $cur.hashCode());
			Object $prev = this.getPrev();
			result = result * PRIME + ($prev == null ? 43 : $prev.hashCode());
			Object $auto = this.getAuto();
			result = result * PRIME + ($auto == null ? 43 : $auto.hashCode());
			Object $targetTitle = this.getTargetTitle();
			result = result * PRIME + ($targetTitle == null ? 43 : $targetTitle.hashCode());
			Object $duration = this.getDuration();
			result = result * PRIME + ($duration == null ? 43 : $duration.hashCode());
			Object $durationL10n = this.getDurationL10n();
			result = result * PRIME + ($durationL10n == null ? 43 : $durationL10n.hashCode());
			Object $expiry = this.getExpiry();
			result = result * PRIME + ($expiry == null ? 43 : $expiry.hashCode());
			Object $flags = this.getFlags();
			result = result * PRIME + ($flags == null ? 43 : $flags.hashCode());
			Object $restrictions = this.getRestrictions();
			result = result * PRIME + ($restrictions == null ? 43 : $restrictions.hashCode());
			Object $oldgroups = this.getOldgroups();
			result = result * PRIME + ($oldgroups == null ? 43 : $oldgroups.hashCode());
			Object $newgroups = this.getNewgroups();
			result = result * PRIME + ($newgroups == null ? 43 : $newgroups.hashCode());
			Object $oldmetadata = this.getOldmetadata();
			result = result * PRIME + ($oldmetadata == null ? 43 : $oldmetadata.hashCode());
			Object $newmetadata = this.getNewmetadata();
			result = result * PRIME + ($newmetadata == null ? 43 : $newmetadata.hashCode());
			Object $ids = this.getIds();
			result = result * PRIME + ($ids == null ? 43 : $ids.hashCode());
			Object $type = this.getType();
			result = result * PRIME + ($type == null ? 43 : $type.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "LogEvent.LogParams(super="
					+ super.toString()
					+ ", userid="
					+ this.getUserid()
					+ ", targetNs="
					+ this.getTargetNs()
					+ ", targetTitle="
					+ this.getTargetTitle()
					+ ", suppressredirect="
					+ this.getSuppressredirect()
					+ ", suppressedredirect="
					+ this.getSuppressedredirect()
					+ ", duration="
					+ this.getDuration()
					+ ", durationL10n="
					+ this.getDurationL10n()
					+ ", expiry="
					+ this.getExpiry()
					+ ", flags="
					+ this.getFlags()
					+ ", sitewide="
					+ this.getSitewide()
					+ ", finalTargetCount="
					+ this.getFinalTargetCount()
					+ ", restrictions="
					+ this.getRestrictions()
					+ ", oldgroups="
					+ this.getOldgroups()
					+ ", newgroups="
					+ this.getNewgroups()
					+ ", oldmetadata="
					+ this.getOldmetadata()
					+ ", newmetadata="
					+ this.getNewmetadata()
					+ ", cur="
					+ this.getCur()
					+ ", prev="
					+ this.getPrev()
					+ ", auto="
					+ this.getAuto()
					+ ", ids="
					+ this.getIds()
					+ ", type="
					+ this.getType()
					+ ")";
		}
	}

	/** integer, not NS: log entries may refer to outdated namespaces */
	@Nullable
	public Integer getNs() {
		return this.ns;
	}

	@Nullable
	public Long getLogid() {
		return this.logid;
	}

	@Nullable
	public PageRef getPage() {
		return this.page;
	}

	@Nullable
	public PageId getLogpage() {
		return this.logpage;
	}

	@Nullable
	public Long getRevid() {
		return this.revid;
	}

	@Nullable
	public LogParams getParams() {
		return this.params;
	}

	@Nullable
	public String getType() {
		return this.type;
	}

	@Nullable
	public String getAction() {
		return this.action;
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
	public String getComment() {
		return this.comment;
	}

	@Nullable
	public Boolean getAnon() {
		return this.anon;
	}

	@Nullable
	public Boolean getDeleted() {
		return this.deleted;
	}

	@Nullable
	public Boolean getSuppressed() {
		return this.suppressed;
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

	@Nullable
	public List<String> getTags() {
		return this.tags;
	}

	/** integer, not NS: log entries may refer to outdated namespaces */
	public void setNs(@Nullable Integer ns) {
		this.ns = ns;
	}

	public void setLogid(@Nullable Long logid) {
		this.logid = logid;
	}

	public void setPage(@Nullable PageRef page) {
		this.page = page;
	}

	public void setLogpage(@Nullable PageId logpage) {
		this.logpage = logpage;
	}

	public void setRevid(@Nullable Long revid) {
		this.revid = revid;
	}

	public void setParams(@Nullable LogParams params) {
		this.params = params;
	}

	public void setType(@Nullable String type) {
		this.type = type;
	}

	public void setAction(@Nullable String action) {
		this.action = action;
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

	public void setComment(@Nullable String comment) {
		this.comment = comment;
	}

	public void setAnon(@Nullable Boolean anon) {
		this.anon = anon;
	}

	public void setDeleted(@Nullable Boolean deleted) {
		this.deleted = deleted;
	}

	public void setSuppressed(@Nullable Boolean suppressed) {
		this.suppressed = suppressed;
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

	public void setTags(@Nullable List<String> tags) {
		this.tags = tags;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof LogEvent)) return false;
		LogEvent other = (LogEvent) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$ns = this.getNs();
		Object other$ns = other.getNs();
		if (this$ns == null ? other$ns != null : !this$ns.equals(other$ns)) return false;
		Object this$logid = this.getLogid();
		Object other$logid = other.getLogid();
		if (this$logid == null ? other$logid != null : !this$logid.equals(other$logid))
			return false;
		Object this$revid = this.getRevid();
		Object other$revid = other.getRevid();
		if (this$revid == null ? other$revid != null : !this$revid.equals(other$revid))
			return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$anon = this.getAnon();
		Object other$anon = other.getAnon();
		if (this$anon == null ? other$anon != null : !this$anon.equals(other$anon)) return false;
		Object this$deleted = this.getDeleted();
		Object other$deleted = other.getDeleted();
		if (this$deleted == null ? other$deleted != null : !this$deleted.equals(other$deleted))
			return false;
		Object this$suppressed = this.getSuppressed();
		Object other$suppressed = other.getSuppressed();
		if (this$suppressed == null
				? other$suppressed != null
				: !this$suppressed.equals(other$suppressed)) return false;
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
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$logpage = this.getLogpage();
		Object other$logpage = other.getLogpage();
		if (this$logpage == null ? other$logpage != null : !this$logpage.equals(other$logpage))
			return false;
		Object this$params = this.getParams();
		Object other$params = other.getParams();
		if (this$params == null ? other$params != null : !this$params.equals(other$params))
			return false;
		Object this$type = this.getType();
		Object other$type = other.getType();
		if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
		Object this$action = this.getAction();
		Object other$action = other.getAction();
		if (this$action == null ? other$action != null : !this$action.equals(other$action))
			return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$tags = this.getTags();
		Object other$tags = other.getTags();
		if (this$tags == null ? other$tags != null : !this$tags.equals(other$tags)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof LogEvent;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $ns = this.getNs();
		result = result * PRIME + ($ns == null ? 43 : $ns.hashCode());
		Object $logid = this.getLogid();
		result = result * PRIME + ($logid == null ? 43 : $logid.hashCode());
		Object $revid = this.getRevid();
		result = result * PRIME + ($revid == null ? 43 : $revid.hashCode());
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $anon = this.getAnon();
		result = result * PRIME + ($anon == null ? 43 : $anon.hashCode());
		Object $deleted = this.getDeleted();
		result = result * PRIME + ($deleted == null ? 43 : $deleted.hashCode());
		Object $suppressed = this.getSuppressed();
		result = result * PRIME + ($suppressed == null ? 43 : $suppressed.hashCode());
		Object $actionhidden = this.getActionhidden();
		result = result * PRIME + ($actionhidden == null ? 43 : $actionhidden.hashCode());
		Object $userhidden = this.getUserhidden();
		result = result * PRIME + ($userhidden == null ? 43 : $userhidden.hashCode());
		Object $commenthidden = this.getCommenthidden();
		result = result * PRIME + ($commenthidden == null ? 43 : $commenthidden.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $logpage = this.getLogpage();
		result = result * PRIME + ($logpage == null ? 43 : $logpage.hashCode());
		Object $params = this.getParams();
		result = result * PRIME + ($params == null ? 43 : $params.hashCode());
		Object $type = this.getType();
		result = result * PRIME + ($type == null ? 43 : $type.hashCode());
		Object $action = this.getAction();
		result = result * PRIME + ($action == null ? 43 : $action.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $tags = this.getTags();
		result = result * PRIME + ($tags == null ? 43 : $tags.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "LogEvent(super="
				+ super.toString()
				+ ", ns="
				+ this.getNs()
				+ ", logid="
				+ this.getLogid()
				+ ", page="
				+ this.getPage()
				+ ", logpage="
				+ this.getLogpage()
				+ ", revid="
				+ this.getRevid()
				+ ", params="
				+ this.getParams()
				+ ", type="
				+ this.getType()
				+ ", action="
				+ this.getAction()
				+ ", user="
				+ this.getUser()
				+ ", userid="
				+ this.getUserid()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", comment="
				+ this.getComment()
				+ ", anon="
				+ this.getAnon()
				+ ", deleted="
				+ this.getDeleted()
				+ ", suppressed="
				+ this.getSuppressed()
				+ ", actionhidden="
				+ this.getActionhidden()
				+ ", userhidden="
				+ this.getUserhidden()
				+ ", commenthidden="
				+ this.getCommenthidden()
				+ ", tags="
				+ this.getTags()
				+ ")";
	}
}
