package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRefFull;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/**
 * One page object as returned by {@code action=query}. The same class is used for {@code
 * query.pages}, {@code list=allpages}, {@code list=imageusage} and the sub-items of {@code
 * prop=linkshere}/{@code prop=transcludedin}.
 *
 * <p>Fields follow <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryInfo.php">includes/Api/ApiQueryInfo.php</a>
 * and the individual prop/list modules. Data for a prop that is not modeled here is still available
 * through {@link AnyJson#get(String)}.
 */
public class Page extends AnyJson {
	@JsonUnwrapped private PageRefFull page;
	@Nullable private NS ns;
	@Nullable private Boolean missing;
	@Nullable private Boolean known;
	@Nullable private Boolean invalid;
	@Nullable private Boolean special;
	@Nullable private Boolean redirect;

	@JsonProperty("new")
	@Nullable
	private Boolean isNew;

	@Nullable private String contentmodel;
	@Nullable private String pagelanguage;
	@Nullable private String pagelanguagehtmlcode;
	@Nullable private String pagelanguagedir;
	@Nullable private Instant touched;
	@Nullable private Long lastrevid;
	@Nullable private Integer length;
	@Nullable private List<Protection> protection;
	@Nullable private List<String> restrictiontypes;
	@Nullable private Boolean watched;
	@Nullable private Integer watchers;
	@Nullable private Integer visitingwatchers;

	/** empty string or an ISO-8601 timestamp */
	@Nullable private String notificationtimestamp;

	@Nullable private PageId talkid;
	@Nullable private PageId subjectid;
	@Nullable private String fullurl;
	@Nullable private String editurl;
	@Nullable private String canonicalurl;
	@Nullable private Boolean readable;
	@Nullable private String displaytitle;
	@Nullable private Map<String, String> varianttitles;
	@Nullable private Map<String, String> pageprops;
	@Nullable private List<Category> categories;
	@Nullable private List<Revision> revisions;
	@Nullable private String imagerepository;
	@Nullable private List<ImageInfo> imageinfo;
	@Nullable private List<Page> linkshere;
	@Nullable private List<Page> transcludedin;

	/** {@code list=querypage} result value (a timestamp or a number as string) */
	@Nullable private String value;

	@Nullable private Instant timestamp;

	/** {@code list=querypage} database row columns not mapped to standard fields */
	@Nullable private DatabaseResult databaseResult;

	/**
	 * Extra database columns returned by {@code list=querypage}. The standard querycache columns
	 * and common page columns are typed; any other column remains available through {@link
	 * AnyJson#get(String)}.
	 */
	public static class DatabaseResult extends AnyJson {
		/** querycache type name */
		@JsonProperty("qc_type")
		@Nullable
		private String qcType;

		@JsonProperty("qc_namespace")
		@Nullable
		private Integer qcNamespace;

		@JsonProperty("qc_title")
		@Nullable
		private PageTitle qcTitle;

		@JsonProperty("qc_value")
		@Nullable
		private Long qcValue;

		/** page table columns exposed by some special QueryPage queries */
		@JsonProperty("page_id")
		@Nullable
		private PageId pageId;

		@JsonProperty("page_namespace")
		@Nullable
		private Integer pageNamespace;

		@JsonProperty("page_title")
		@Nullable
		private PageTitle pageTitle;

		@JsonProperty("page_len")
		@Nullable
		private Long pageLen;

		@JsonProperty("page_is_redirect")
		@Nullable
		private Boolean pageIsRedirect;

		/** querycache type name */
		@Nullable
		public String getQcType() {
			return this.qcType;
		}

		@Nullable
		public Integer getQcNamespace() {
			return this.qcNamespace;
		}

		@Nullable
		public PageTitle getQcTitle() {
			return this.qcTitle;
		}

		@Nullable
		public Long getQcValue() {
			return this.qcValue;
		}

		/** page table columns exposed by some special QueryPage queries */
		@Nullable
		public PageId getPageId() {
			return this.pageId;
		}

		@Nullable
		public Integer getPageNamespace() {
			return this.pageNamespace;
		}

		@Nullable
		public PageTitle getPageTitle() {
			return this.pageTitle;
		}

		@Nullable
		public Long getPageLen() {
			return this.pageLen;
		}

		@Nullable
		public Boolean getPageIsRedirect() {
			return this.pageIsRedirect;
		}

		/** querycache type name */
		public void setQcType(@Nullable String qcType) {
			this.qcType = qcType;
		}

		public void setQcNamespace(@Nullable Integer qcNamespace) {
			this.qcNamespace = qcNamespace;
		}

		public void setQcTitle(@Nullable PageTitle qcTitle) {
			this.qcTitle = qcTitle;
		}

		public void setQcValue(@Nullable Long qcValue) {
			this.qcValue = qcValue;
		}

		/** page table columns exposed by some special QueryPage queries */
		public void setPageId(@Nullable PageId pageId) {
			this.pageId = pageId;
		}

		public void setPageNamespace(@Nullable Integer pageNamespace) {
			this.pageNamespace = pageNamespace;
		}

		public void setPageTitle(@Nullable PageTitle pageTitle) {
			this.pageTitle = pageTitle;
		}

		public void setPageLen(@Nullable Long pageLen) {
			this.pageLen = pageLen;
		}

		public void setPageIsRedirect(@Nullable Boolean pageIsRedirect) {
			this.pageIsRedirect = pageIsRedirect;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof Page.DatabaseResult)) return false;
			Page.DatabaseResult other = (Page.DatabaseResult) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$qcNamespace = this.getQcNamespace();
			Object other$qcNamespace = other.getQcNamespace();
			if (this$qcNamespace == null
					? other$qcNamespace != null
					: !this$qcNamespace.equals(other$qcNamespace)) return false;
			Object this$qcValue = this.getQcValue();
			Object other$qcValue = other.getQcValue();
			if (this$qcValue == null ? other$qcValue != null : !this$qcValue.equals(other$qcValue))
				return false;
			Object this$pageNamespace = this.getPageNamespace();
			Object other$pageNamespace = other.getPageNamespace();
			if (this$pageNamespace == null
					? other$pageNamespace != null
					: !this$pageNamespace.equals(other$pageNamespace)) return false;
			Object this$pageLen = this.getPageLen();
			Object other$pageLen = other.getPageLen();
			if (this$pageLen == null ? other$pageLen != null : !this$pageLen.equals(other$pageLen))
				return false;
			Object this$pageIsRedirect = this.getPageIsRedirect();
			Object other$pageIsRedirect = other.getPageIsRedirect();
			if (this$pageIsRedirect == null
					? other$pageIsRedirect != null
					: !this$pageIsRedirect.equals(other$pageIsRedirect)) return false;
			Object this$qcType = this.getQcType();
			Object other$qcType = other.getQcType();
			if (this$qcType == null ? other$qcType != null : !this$qcType.equals(other$qcType))
				return false;
			Object this$qcTitle = this.getQcTitle();
			Object other$qcTitle = other.getQcTitle();
			if (this$qcTitle == null ? other$qcTitle != null : !this$qcTitle.equals(other$qcTitle))
				return false;
			Object this$pageId = this.getPageId();
			Object other$pageId = other.getPageId();
			if (this$pageId == null ? other$pageId != null : !this$pageId.equals(other$pageId))
				return false;
			Object this$pageTitle = this.getPageTitle();
			Object other$pageTitle = other.getPageTitle();
			if (this$pageTitle == null
					? other$pageTitle != null
					: !this$pageTitle.equals(other$pageTitle)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof Page.DatabaseResult;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $qcNamespace = this.getQcNamespace();
			result = result * PRIME + ($qcNamespace == null ? 43 : $qcNamespace.hashCode());
			Object $qcValue = this.getQcValue();
			result = result * PRIME + ($qcValue == null ? 43 : $qcValue.hashCode());
			Object $pageNamespace = this.getPageNamespace();
			result = result * PRIME + ($pageNamespace == null ? 43 : $pageNamespace.hashCode());
			Object $pageLen = this.getPageLen();
			result = result * PRIME + ($pageLen == null ? 43 : $pageLen.hashCode());
			Object $pageIsRedirect = this.getPageIsRedirect();
			result = result * PRIME + ($pageIsRedirect == null ? 43 : $pageIsRedirect.hashCode());
			Object $qcType = this.getQcType();
			result = result * PRIME + ($qcType == null ? 43 : $qcType.hashCode());
			Object $qcTitle = this.getQcTitle();
			result = result * PRIME + ($qcTitle == null ? 43 : $qcTitle.hashCode());
			Object $pageId = this.getPageId();
			result = result * PRIME + ($pageId == null ? 43 : $pageId.hashCode());
			Object $pageTitle = this.getPageTitle();
			result = result * PRIME + ($pageTitle == null ? 43 : $pageTitle.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "Page.DatabaseResult(super="
					+ super.toString()
					+ ", qcType="
					+ this.getQcType()
					+ ", qcNamespace="
					+ this.getQcNamespace()
					+ ", qcTitle="
					+ this.getQcTitle()
					+ ", qcValue="
					+ this.getQcValue()
					+ ", pageId="
					+ this.getPageId()
					+ ", pageNamespace="
					+ this.getPageNamespace()
					+ ", pageTitle="
					+ this.getPageTitle()
					+ ", pageLen="
					+ this.getPageLen()
					+ ", pageIsRedirect="
					+ this.getPageIsRedirect()
					+ ")";
		}
	}

	public PageRefFull getPage() {
		return this.page;
	}

	@Nullable
	public NS getNs() {
		return this.ns;
	}

	@Nullable
	public Boolean getMissing() {
		return this.missing;
	}

	@Nullable
	public Boolean getKnown() {
		return this.known;
	}

	@Nullable
	public Boolean getInvalid() {
		return this.invalid;
	}

	@Nullable
	public Boolean getSpecial() {
		return this.special;
	}

	@Nullable
	public Boolean getRedirect() {
		return this.redirect;
	}

	@Nullable
	public Boolean getIsNew() {
		return this.isNew;
	}

	@Nullable
	public String getContentmodel() {
		return this.contentmodel;
	}

	@Nullable
	public String getPagelanguage() {
		return this.pagelanguage;
	}

	@Nullable
	public String getPagelanguagehtmlcode() {
		return this.pagelanguagehtmlcode;
	}

	@Nullable
	public String getPagelanguagedir() {
		return this.pagelanguagedir;
	}

	@Nullable
	public Instant getTouched() {
		return this.touched;
	}

	@Nullable
	public Long getLastrevid() {
		return this.lastrevid;
	}

	@Nullable
	public Integer getLength() {
		return this.length;
	}

	@Nullable
	public List<Protection> getProtection() {
		return this.protection;
	}

	@Nullable
	public List<String> getRestrictiontypes() {
		return this.restrictiontypes;
	}

	@Nullable
	public Boolean getWatched() {
		return this.watched;
	}

	@Nullable
	public Integer getWatchers() {
		return this.watchers;
	}

	@Nullable
	public Integer getVisitingwatchers() {
		return this.visitingwatchers;
	}

	/** empty string or an ISO-8601 timestamp */
	@Nullable
	public String getNotificationtimestamp() {
		return this.notificationtimestamp;
	}

	@Nullable
	public PageId getTalkid() {
		return this.talkid;
	}

	@Nullable
	public PageId getSubjectid() {
		return this.subjectid;
	}

	@Nullable
	public String getFullurl() {
		return this.fullurl;
	}

	@Nullable
	public String getEditurl() {
		return this.editurl;
	}

	@Nullable
	public String getCanonicalurl() {
		return this.canonicalurl;
	}

	@Nullable
	public Boolean getReadable() {
		return this.readable;
	}

	@Nullable
	public String getDisplaytitle() {
		return this.displaytitle;
	}

	@Nullable
	public Map<String, String> getVarianttitles() {
		return this.varianttitles;
	}

	@Nullable
	public Map<String, String> getPageprops() {
		return this.pageprops;
	}

	@Nullable
	public List<Category> getCategories() {
		return this.categories;
	}

	@Nullable
	public List<Revision> getRevisions() {
		return this.revisions;
	}

	@Nullable
	public String getImagerepository() {
		return this.imagerepository;
	}

	@Nullable
	public List<ImageInfo> getImageinfo() {
		return this.imageinfo;
	}

	@Nullable
	public List<Page> getLinkshere() {
		return this.linkshere;
	}

	@Nullable
	public List<Page> getTranscludedin() {
		return this.transcludedin;
	}

	/** {@code list=querypage} result value (a timestamp or a number as string) */
	@Nullable
	public String getValue() {
		return this.value;
	}

	@Nullable
	public Instant getTimestamp() {
		return this.timestamp;
	}

	/** {@code list=querypage} database row columns not mapped to standard fields */
	@Nullable
	public DatabaseResult getDatabaseResult() {
		return this.databaseResult;
	}

	public void setPage(PageRefFull page) {
		this.page = page;
	}

	public void setNs(@Nullable NS ns) {
		this.ns = ns;
	}

	public void setMissing(@Nullable Boolean missing) {
		this.missing = missing;
	}

	public void setKnown(@Nullable Boolean known) {
		this.known = known;
	}

	public void setInvalid(@Nullable Boolean invalid) {
		this.invalid = invalid;
	}

	public void setSpecial(@Nullable Boolean special) {
		this.special = special;
	}

	public void setRedirect(@Nullable Boolean redirect) {
		this.redirect = redirect;
	}

	public void setIsNew(@Nullable Boolean isNew) {
		this.isNew = isNew;
	}

	public void setContentmodel(@Nullable String contentmodel) {
		this.contentmodel = contentmodel;
	}

	public void setPagelanguage(@Nullable String pagelanguage) {
		this.pagelanguage = pagelanguage;
	}

	public void setPagelanguagehtmlcode(@Nullable String pagelanguagehtmlcode) {
		this.pagelanguagehtmlcode = pagelanguagehtmlcode;
	}

	public void setPagelanguagedir(@Nullable String pagelanguagedir) {
		this.pagelanguagedir = pagelanguagedir;
	}

	public void setTouched(@Nullable Instant touched) {
		this.touched = touched;
	}

	public void setLastrevid(@Nullable Long lastrevid) {
		this.lastrevid = lastrevid;
	}

	public void setLength(@Nullable Integer length) {
		this.length = length;
	}

	public void setProtection(@Nullable List<Protection> protection) {
		this.protection = protection;
	}

	public void setRestrictiontypes(@Nullable List<String> restrictiontypes) {
		this.restrictiontypes = restrictiontypes;
	}

	public void setWatched(@Nullable Boolean watched) {
		this.watched = watched;
	}

	public void setWatchers(@Nullable Integer watchers) {
		this.watchers = watchers;
	}

	public void setVisitingwatchers(@Nullable Integer visitingwatchers) {
		this.visitingwatchers = visitingwatchers;
	}

	/** empty string or an ISO-8601 timestamp */
	public void setNotificationtimestamp(@Nullable String notificationtimestamp) {
		this.notificationtimestamp = notificationtimestamp;
	}

	public void setTalkid(@Nullable PageId talkid) {
		this.talkid = talkid;
	}

	public void setSubjectid(@Nullable PageId subjectid) {
		this.subjectid = subjectid;
	}

	public void setFullurl(@Nullable String fullurl) {
		this.fullurl = fullurl;
	}

	public void setEditurl(@Nullable String editurl) {
		this.editurl = editurl;
	}

	public void setCanonicalurl(@Nullable String canonicalurl) {
		this.canonicalurl = canonicalurl;
	}

	public void setReadable(@Nullable Boolean readable) {
		this.readable = readable;
	}

	public void setDisplaytitle(@Nullable String displaytitle) {
		this.displaytitle = displaytitle;
	}

	public void setVarianttitles(@Nullable Map<String, String> varianttitles) {
		this.varianttitles = varianttitles;
	}

	public void setPageprops(@Nullable Map<String, String> pageprops) {
		this.pageprops = pageprops;
	}

	public void setCategories(@Nullable List<Category> categories) {
		this.categories = categories;
	}

	public void setRevisions(@Nullable List<Revision> revisions) {
		this.revisions = revisions;
	}

	public void setImagerepository(@Nullable String imagerepository) {
		this.imagerepository = imagerepository;
	}

	public void setImageinfo(@Nullable List<ImageInfo> imageinfo) {
		this.imageinfo = imageinfo;
	}

	public void setLinkshere(@Nullable List<Page> linkshere) {
		this.linkshere = linkshere;
	}

	public void setTranscludedin(@Nullable List<Page> transcludedin) {
		this.transcludedin = transcludedin;
	}

	/** {@code list=querypage} result value (a timestamp or a number as string) */
	public void setValue(@Nullable String value) {
		this.value = value;
	}

	public void setTimestamp(@Nullable Instant timestamp) {
		this.timestamp = timestamp;
	}

	/** {@code list=querypage} database row columns not mapped to standard fields */
	public void setDatabaseResult(@Nullable DatabaseResult databaseResult) {
		this.databaseResult = databaseResult;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Page)) return false;
		Page other = (Page) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$missing = this.getMissing();
		Object other$missing = other.getMissing();
		if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
			return false;
		Object this$known = this.getKnown();
		Object other$known = other.getKnown();
		if (this$known == null ? other$known != null : !this$known.equals(other$known))
			return false;
		Object this$invalid = this.getInvalid();
		Object other$invalid = other.getInvalid();
		if (this$invalid == null ? other$invalid != null : !this$invalid.equals(other$invalid))
			return false;
		Object this$special = this.getSpecial();
		Object other$special = other.getSpecial();
		if (this$special == null ? other$special != null : !this$special.equals(other$special))
			return false;
		Object this$redirect = this.getRedirect();
		Object other$redirect = other.getRedirect();
		if (this$redirect == null ? other$redirect != null : !this$redirect.equals(other$redirect))
			return false;
		Object this$isNew = this.getIsNew();
		Object other$isNew = other.getIsNew();
		if (this$isNew == null ? other$isNew != null : !this$isNew.equals(other$isNew))
			return false;
		Object this$lastrevid = this.getLastrevid();
		Object other$lastrevid = other.getLastrevid();
		if (this$lastrevid == null
				? other$lastrevid != null
				: !this$lastrevid.equals(other$lastrevid)) return false;
		Object this$length = this.getLength();
		Object other$length = other.getLength();
		if (this$length == null ? other$length != null : !this$length.equals(other$length))
			return false;
		Object this$watched = this.getWatched();
		Object other$watched = other.getWatched();
		if (this$watched == null ? other$watched != null : !this$watched.equals(other$watched))
			return false;
		Object this$watchers = this.getWatchers();
		Object other$watchers = other.getWatchers();
		if (this$watchers == null ? other$watchers != null : !this$watchers.equals(other$watchers))
			return false;
		Object this$visitingwatchers = this.getVisitingwatchers();
		Object other$visitingwatchers = other.getVisitingwatchers();
		if (this$visitingwatchers == null
				? other$visitingwatchers != null
				: !this$visitingwatchers.equals(other$visitingwatchers)) return false;
		Object this$readable = this.getReadable();
		Object other$readable = other.getReadable();
		if (this$readable == null ? other$readable != null : !this$readable.equals(other$readable))
			return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$ns = this.getNs();
		Object other$ns = other.getNs();
		if (this$ns == null ? other$ns != null : !this$ns.equals(other$ns)) return false;
		Object this$contentmodel = this.getContentmodel();
		Object other$contentmodel = other.getContentmodel();
		if (this$contentmodel == null
				? other$contentmodel != null
				: !this$contentmodel.equals(other$contentmodel)) return false;
		Object this$pagelanguage = this.getPagelanguage();
		Object other$pagelanguage = other.getPagelanguage();
		if (this$pagelanguage == null
				? other$pagelanguage != null
				: !this$pagelanguage.equals(other$pagelanguage)) return false;
		Object this$pagelanguagehtmlcode = this.getPagelanguagehtmlcode();
		Object other$pagelanguagehtmlcode = other.getPagelanguagehtmlcode();
		if (this$pagelanguagehtmlcode == null
				? other$pagelanguagehtmlcode != null
				: !this$pagelanguagehtmlcode.equals(other$pagelanguagehtmlcode)) return false;
		Object this$pagelanguagedir = this.getPagelanguagedir();
		Object other$pagelanguagedir = other.getPagelanguagedir();
		if (this$pagelanguagedir == null
				? other$pagelanguagedir != null
				: !this$pagelanguagedir.equals(other$pagelanguagedir)) return false;
		Object this$touched = this.getTouched();
		Object other$touched = other.getTouched();
		if (this$touched == null ? other$touched != null : !this$touched.equals(other$touched))
			return false;
		Object this$protection = this.getProtection();
		Object other$protection = other.getProtection();
		if (this$protection == null
				? other$protection != null
				: !this$protection.equals(other$protection)) return false;
		Object this$restrictiontypes = this.getRestrictiontypes();
		Object other$restrictiontypes = other.getRestrictiontypes();
		if (this$restrictiontypes == null
				? other$restrictiontypes != null
				: !this$restrictiontypes.equals(other$restrictiontypes)) return false;
		Object this$notificationtimestamp = this.getNotificationtimestamp();
		Object other$notificationtimestamp = other.getNotificationtimestamp();
		if (this$notificationtimestamp == null
				? other$notificationtimestamp != null
				: !this$notificationtimestamp.equals(other$notificationtimestamp)) return false;
		Object this$talkid = this.getTalkid();
		Object other$talkid = other.getTalkid();
		if (this$talkid == null ? other$talkid != null : !this$talkid.equals(other$talkid))
			return false;
		Object this$subjectid = this.getSubjectid();
		Object other$subjectid = other.getSubjectid();
		if (this$subjectid == null
				? other$subjectid != null
				: !this$subjectid.equals(other$subjectid)) return false;
		Object this$fullurl = this.getFullurl();
		Object other$fullurl = other.getFullurl();
		if (this$fullurl == null ? other$fullurl != null : !this$fullurl.equals(other$fullurl))
			return false;
		Object this$editurl = this.getEditurl();
		Object other$editurl = other.getEditurl();
		if (this$editurl == null ? other$editurl != null : !this$editurl.equals(other$editurl))
			return false;
		Object this$canonicalurl = this.getCanonicalurl();
		Object other$canonicalurl = other.getCanonicalurl();
		if (this$canonicalurl == null
				? other$canonicalurl != null
				: !this$canonicalurl.equals(other$canonicalurl)) return false;
		Object this$displaytitle = this.getDisplaytitle();
		Object other$displaytitle = other.getDisplaytitle();
		if (this$displaytitle == null
				? other$displaytitle != null
				: !this$displaytitle.equals(other$displaytitle)) return false;
		Object this$varianttitles = this.getVarianttitles();
		Object other$varianttitles = other.getVarianttitles();
		if (this$varianttitles == null
				? other$varianttitles != null
				: !this$varianttitles.equals(other$varianttitles)) return false;
		Object this$pageprops = this.getPageprops();
		Object other$pageprops = other.getPageprops();
		if (this$pageprops == null
				? other$pageprops != null
				: !this$pageprops.equals(other$pageprops)) return false;
		Object this$categories = this.getCategories();
		Object other$categories = other.getCategories();
		if (this$categories == null
				? other$categories != null
				: !this$categories.equals(other$categories)) return false;
		Object this$revisions = this.getRevisions();
		Object other$revisions = other.getRevisions();
		if (this$revisions == null
				? other$revisions != null
				: !this$revisions.equals(other$revisions)) return false;
		Object this$imagerepository = this.getImagerepository();
		Object other$imagerepository = other.getImagerepository();
		if (this$imagerepository == null
				? other$imagerepository != null
				: !this$imagerepository.equals(other$imagerepository)) return false;
		Object this$imageinfo = this.getImageinfo();
		Object other$imageinfo = other.getImageinfo();
		if (this$imageinfo == null
				? other$imageinfo != null
				: !this$imageinfo.equals(other$imageinfo)) return false;
		Object this$linkshere = this.getLinkshere();
		Object other$linkshere = other.getLinkshere();
		if (this$linkshere == null
				? other$linkshere != null
				: !this$linkshere.equals(other$linkshere)) return false;
		Object this$transcludedin = this.getTranscludedin();
		Object other$transcludedin = other.getTranscludedin();
		if (this$transcludedin == null
				? other$transcludedin != null
				: !this$transcludedin.equals(other$transcludedin)) return false;
		Object this$value = this.getValue();
		Object other$value = other.getValue();
		if (this$value == null ? other$value != null : !this$value.equals(other$value))
			return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$databaseResult = this.getDatabaseResult();
		Object other$databaseResult = other.getDatabaseResult();
		if (this$databaseResult == null
				? other$databaseResult != null
				: !this$databaseResult.equals(other$databaseResult)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Page;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $missing = this.getMissing();
		result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
		Object $known = this.getKnown();
		result = result * PRIME + ($known == null ? 43 : $known.hashCode());
		Object $invalid = this.getInvalid();
		result = result * PRIME + ($invalid == null ? 43 : $invalid.hashCode());
		Object $special = this.getSpecial();
		result = result * PRIME + ($special == null ? 43 : $special.hashCode());
		Object $redirect = this.getRedirect();
		result = result * PRIME + ($redirect == null ? 43 : $redirect.hashCode());
		Object $isNew = this.getIsNew();
		result = result * PRIME + ($isNew == null ? 43 : $isNew.hashCode());
		Object $lastrevid = this.getLastrevid();
		result = result * PRIME + ($lastrevid == null ? 43 : $lastrevid.hashCode());
		Object $length = this.getLength();
		result = result * PRIME + ($length == null ? 43 : $length.hashCode());
		Object $watched = this.getWatched();
		result = result * PRIME + ($watched == null ? 43 : $watched.hashCode());
		Object $watchers = this.getWatchers();
		result = result * PRIME + ($watchers == null ? 43 : $watchers.hashCode());
		Object $visitingwatchers = this.getVisitingwatchers();
		result = result * PRIME + ($visitingwatchers == null ? 43 : $visitingwatchers.hashCode());
		Object $readable = this.getReadable();
		result = result * PRIME + ($readable == null ? 43 : $readable.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $ns = this.getNs();
		result = result * PRIME + ($ns == null ? 43 : $ns.hashCode());
		Object $contentmodel = this.getContentmodel();
		result = result * PRIME + ($contentmodel == null ? 43 : $contentmodel.hashCode());
		Object $pagelanguage = this.getPagelanguage();
		result = result * PRIME + ($pagelanguage == null ? 43 : $pagelanguage.hashCode());
		Object $pagelanguagehtmlcode = this.getPagelanguagehtmlcode();
		result =
				result * PRIME
						+ ($pagelanguagehtmlcode == null ? 43 : $pagelanguagehtmlcode.hashCode());
		Object $pagelanguagedir = this.getPagelanguagedir();
		result = result * PRIME + ($pagelanguagedir == null ? 43 : $pagelanguagedir.hashCode());
		Object $touched = this.getTouched();
		result = result * PRIME + ($touched == null ? 43 : $touched.hashCode());
		Object $protection = this.getProtection();
		result = result * PRIME + ($protection == null ? 43 : $protection.hashCode());
		Object $restrictiontypes = this.getRestrictiontypes();
		result = result * PRIME + ($restrictiontypes == null ? 43 : $restrictiontypes.hashCode());
		Object $notificationtimestamp = this.getNotificationtimestamp();
		result =
				result * PRIME
						+ ($notificationtimestamp == null ? 43 : $notificationtimestamp.hashCode());
		Object $talkid = this.getTalkid();
		result = result * PRIME + ($talkid == null ? 43 : $talkid.hashCode());
		Object $subjectid = this.getSubjectid();
		result = result * PRIME + ($subjectid == null ? 43 : $subjectid.hashCode());
		Object $fullurl = this.getFullurl();
		result = result * PRIME + ($fullurl == null ? 43 : $fullurl.hashCode());
		Object $editurl = this.getEditurl();
		result = result * PRIME + ($editurl == null ? 43 : $editurl.hashCode());
		Object $canonicalurl = this.getCanonicalurl();
		result = result * PRIME + ($canonicalurl == null ? 43 : $canonicalurl.hashCode());
		Object $displaytitle = this.getDisplaytitle();
		result = result * PRIME + ($displaytitle == null ? 43 : $displaytitle.hashCode());
		Object $varianttitles = this.getVarianttitles();
		result = result * PRIME + ($varianttitles == null ? 43 : $varianttitles.hashCode());
		Object $pageprops = this.getPageprops();
		result = result * PRIME + ($pageprops == null ? 43 : $pageprops.hashCode());
		Object $categories = this.getCategories();
		result = result * PRIME + ($categories == null ? 43 : $categories.hashCode());
		Object $revisions = this.getRevisions();
		result = result * PRIME + ($revisions == null ? 43 : $revisions.hashCode());
		Object $imagerepository = this.getImagerepository();
		result = result * PRIME + ($imagerepository == null ? 43 : $imagerepository.hashCode());
		Object $imageinfo = this.getImageinfo();
		result = result * PRIME + ($imageinfo == null ? 43 : $imageinfo.hashCode());
		Object $linkshere = this.getLinkshere();
		result = result * PRIME + ($linkshere == null ? 43 : $linkshere.hashCode());
		Object $transcludedin = this.getTranscludedin();
		result = result * PRIME + ($transcludedin == null ? 43 : $transcludedin.hashCode());
		Object $value = this.getValue();
		result = result * PRIME + ($value == null ? 43 : $value.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $databaseResult = this.getDatabaseResult();
		result = result * PRIME + ($databaseResult == null ? 43 : $databaseResult.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Page(super="
				+ super.toString()
				+ ", page="
				+ this.getPage()
				+ ", ns="
				+ this.getNs()
				+ ", missing="
				+ this.getMissing()
				+ ", known="
				+ this.getKnown()
				+ ", invalid="
				+ this.getInvalid()
				+ ", special="
				+ this.getSpecial()
				+ ", redirect="
				+ this.getRedirect()
				+ ", isNew="
				+ this.getIsNew()
				+ ", contentmodel="
				+ this.getContentmodel()
				+ ", pagelanguage="
				+ this.getPagelanguage()
				+ ", pagelanguagehtmlcode="
				+ this.getPagelanguagehtmlcode()
				+ ", pagelanguagedir="
				+ this.getPagelanguagedir()
				+ ", touched="
				+ this.getTouched()
				+ ", lastrevid="
				+ this.getLastrevid()
				+ ", length="
				+ this.getLength()
				+ ", protection="
				+ this.getProtection()
				+ ", restrictiontypes="
				+ this.getRestrictiontypes()
				+ ", watched="
				+ this.getWatched()
				+ ", watchers="
				+ this.getWatchers()
				+ ", visitingwatchers="
				+ this.getVisitingwatchers()
				+ ", notificationtimestamp="
				+ this.getNotificationtimestamp()
				+ ", talkid="
				+ this.getTalkid()
				+ ", subjectid="
				+ this.getSubjectid()
				+ ", fullurl="
				+ this.getFullurl()
				+ ", editurl="
				+ this.getEditurl()
				+ ", canonicalurl="
				+ this.getCanonicalurl()
				+ ", readable="
				+ this.getReadable()
				+ ", displaytitle="
				+ this.getDisplaytitle()
				+ ", varianttitles="
				+ this.getVarianttitles()
				+ ", pageprops="
				+ this.getPageprops()
				+ ", categories="
				+ this.getCategories()
				+ ", revisions="
				+ this.getRevisions()
				+ ", imagerepository="
				+ this.getImagerepository()
				+ ", imageinfo="
				+ this.getImageinfo()
				+ ", linkshere="
				+ this.getLinkshere()
				+ ", transcludedin="
				+ this.getTranscludedin()
				+ ", value="
				+ this.getValue()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", databaseResult="
				+ this.getDatabaseResult()
				+ ")";
	}
}
