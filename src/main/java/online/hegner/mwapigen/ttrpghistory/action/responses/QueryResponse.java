package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/**
 * Response body of <a href="https://www.mediawiki.org/wiki/API:Query">action=query</a>. It models
 * the stable query envelope; the page/prop-specific data lives in {@link Page} and its nested
 * types, and unknown props remain available through {@link AnyJson#get(String)}.
 *
 * <p>See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQuery.php">includes/Api/ApiQuery.php</a>
 * and <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiPageSet.php">includes/Api/ApiPageSet.php</a>.
 */
public class QueryResponse extends AnyJson implements ApiResponse {
	@Nullable private List<Page> pages;
	@Nullable private Map<String, String> tokens;
	@Nullable private List<User> allusers;
	@Nullable private List<LogEvent> logevents;
	@Nullable private List<RecentChange> recentchanges;
	@Nullable private List<Page> allpages;
	@Nullable private List<Page> imageusage;
	@Nullable private QueryPage querypage;
	// title normalization / redirect resolution / language conversion
	@Nullable private List<Normalized> normalized;
	@Nullable private List<Redirect> redirects;
	@Nullable private List<Converted> converted;
	@Nullable private List<InterwikiTitle> interwiki;
	@Nullable private List<BadRevId> badrevids;
	@Nullable private List<PageId> pageids;

	/** {@code list=querypage} wrapper; the special page columns are per-page. */
	public static class QueryPage extends AnyJson {
		@Nullable private String name;
		@Nullable private Boolean disabled;
		@Nullable private Boolean cached;
		@Nullable private Instant cachedtimestamp;
		@Nullable private Integer maxresults;
		@Nullable private List<Page> results;

		@Nullable
		public String getName() {
			return this.name;
		}

		@Nullable
		public Boolean getDisabled() {
			return this.disabled;
		}

		@Nullable
		public Boolean getCached() {
			return this.cached;
		}

		@Nullable
		public Instant getCachedtimestamp() {
			return this.cachedtimestamp;
		}

		@Nullable
		public Integer getMaxresults() {
			return this.maxresults;
		}

		@Nullable
		public List<Page> getResults() {
			return this.results;
		}

		public void setName(@Nullable String name) {
			this.name = name;
		}

		public void setDisabled(@Nullable Boolean disabled) {
			this.disabled = disabled;
		}

		public void setCached(@Nullable Boolean cached) {
			this.cached = cached;
		}

		public void setCachedtimestamp(@Nullable Instant cachedtimestamp) {
			this.cachedtimestamp = cachedtimestamp;
		}

		public void setMaxresults(@Nullable Integer maxresults) {
			this.maxresults = maxresults;
		}

		public void setResults(@Nullable List<Page> results) {
			this.results = results;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.QueryPage)) return false;
			QueryResponse.QueryPage other = (QueryResponse.QueryPage) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$disabled = this.getDisabled();
			Object other$disabled = other.getDisabled();
			if (this$disabled == null
					? other$disabled != null
					: !this$disabled.equals(other$disabled)) return false;
			Object this$cached = this.getCached();
			Object other$cached = other.getCached();
			if (this$cached == null ? other$cached != null : !this$cached.equals(other$cached))
				return false;
			Object this$maxresults = this.getMaxresults();
			Object other$maxresults = other.getMaxresults();
			if (this$maxresults == null
					? other$maxresults != null
					: !this$maxresults.equals(other$maxresults)) return false;
			Object this$name = this.getName();
			Object other$name = other.getName();
			if (this$name == null ? other$name != null : !this$name.equals(other$name))
				return false;
			Object this$cachedtimestamp = this.getCachedtimestamp();
			Object other$cachedtimestamp = other.getCachedtimestamp();
			if (this$cachedtimestamp == null
					? other$cachedtimestamp != null
					: !this$cachedtimestamp.equals(other$cachedtimestamp)) return false;
			Object this$results = this.getResults();
			Object other$results = other.getResults();
			if (this$results == null ? other$results != null : !this$results.equals(other$results))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.QueryPage;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $disabled = this.getDisabled();
			result = result * PRIME + ($disabled == null ? 43 : $disabled.hashCode());
			Object $cached = this.getCached();
			result = result * PRIME + ($cached == null ? 43 : $cached.hashCode());
			Object $maxresults = this.getMaxresults();
			result = result * PRIME + ($maxresults == null ? 43 : $maxresults.hashCode());
			Object $name = this.getName();
			result = result * PRIME + ($name == null ? 43 : $name.hashCode());
			Object $cachedtimestamp = this.getCachedtimestamp();
			result = result * PRIME + ($cachedtimestamp == null ? 43 : $cachedtimestamp.hashCode());
			Object $results = this.getResults();
			result = result * PRIME + ($results == null ? 43 : $results.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "QueryResponse.QueryPage(super="
					+ super.toString()
					+ ", name="
					+ this.getName()
					+ ", disabled="
					+ this.getDisabled()
					+ ", cached="
					+ this.getCached()
					+ ", cachedtimestamp="
					+ this.getCachedtimestamp()
					+ ", maxresults="
					+ this.getMaxresults()
					+ ", results="
					+ this.getResults()
					+ ")";
		}
	}

	/** maps the title as requested to the normalized title */
	public static class Normalized {
		private PageTitle from;
		private PageTitle to;
		@Nullable private Boolean fromencoded;

		public PageTitle getFrom() {
			return this.from;
		}

		public PageTitle getTo() {
			return this.to;
		}

		@Nullable
		public Boolean getFromencoded() {
			return this.fromencoded;
		}

		public void setFrom(PageTitle from) {
			this.from = from;
		}

		public void setTo(PageTitle to) {
			this.to = to;
		}

		public void setFromencoded(@Nullable Boolean fromencoded) {
			this.fromencoded = fromencoded;
		}

		@Override
		public String toString() {
			return "QueryResponse.Normalized(from="
					+ this.getFrom()
					+ ", to="
					+ this.getTo()
					+ ", fromencoded="
					+ this.getFromencoded()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.Normalized)) return false;
			QueryResponse.Normalized other = (QueryResponse.Normalized) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$fromencoded = this.getFromencoded();
			Object other$fromencoded = other.getFromencoded();
			if (this$fromencoded == null
					? other$fromencoded != null
					: !this$fromencoded.equals(other$fromencoded)) return false;
			Object this$from = this.getFrom();
			Object other$from = other.getFrom();
			if (this$from == null ? other$from != null : !this$from.equals(other$from))
				return false;
			Object this$to = this.getTo();
			Object other$to = other.getTo();
			if (this$to == null ? other$to != null : !this$to.equals(other$to)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.Normalized;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $fromencoded = this.getFromencoded();
			result = result * PRIME + ($fromencoded == null ? 43 : $fromencoded.hashCode());
			Object $from = this.getFrom();
			result = result * PRIME + ($from == null ? 43 : $from.hashCode());
			Object $to = this.getTo();
			result = result * PRIME + ($to == null ? 43 : $to.hashCode());
			return result;
		}
	}

	/** maps a redirect title to its target */
	public static class Redirect {
		private PageTitle from;
		private PageTitle to;
		@Nullable private String tofragment;
		@Nullable private String tointerwiki;

		public PageTitle getFrom() {
			return this.from;
		}

		public PageTitle getTo() {
			return this.to;
		}

		@Nullable
		public String getTofragment() {
			return this.tofragment;
		}

		@Nullable
		public String getTointerwiki() {
			return this.tointerwiki;
		}

		public void setFrom(PageTitle from) {
			this.from = from;
		}

		public void setTo(PageTitle to) {
			this.to = to;
		}

		public void setTofragment(@Nullable String tofragment) {
			this.tofragment = tofragment;
		}

		public void setTointerwiki(@Nullable String tointerwiki) {
			this.tointerwiki = tointerwiki;
		}

		@Override
		public String toString() {
			return "QueryResponse.Redirect(from="
					+ this.getFrom()
					+ ", to="
					+ this.getTo()
					+ ", tofragment="
					+ this.getTofragment()
					+ ", tointerwiki="
					+ this.getTointerwiki()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.Redirect)) return false;
			QueryResponse.Redirect other = (QueryResponse.Redirect) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$from = this.getFrom();
			Object other$from = other.getFrom();
			if (this$from == null ? other$from != null : !this$from.equals(other$from))
				return false;
			Object this$to = this.getTo();
			Object other$to = other.getTo();
			if (this$to == null ? other$to != null : !this$to.equals(other$to)) return false;
			Object this$tofragment = this.getTofragment();
			Object other$tofragment = other.getTofragment();
			if (this$tofragment == null
					? other$tofragment != null
					: !this$tofragment.equals(other$tofragment)) return false;
			Object this$tointerwiki = this.getTointerwiki();
			Object other$tointerwiki = other.getTointerwiki();
			if (this$tointerwiki == null
					? other$tointerwiki != null
					: !this$tointerwiki.equals(other$tointerwiki)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.Redirect;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $from = this.getFrom();
			result = result * PRIME + ($from == null ? 43 : $from.hashCode());
			Object $to = this.getTo();
			result = result * PRIME + ($to == null ? 43 : $to.hashCode());
			Object $tofragment = this.getTofragment();
			result = result * PRIME + ($tofragment == null ? 43 : $tofragment.hashCode());
			Object $tointerwiki = this.getTointerwiki();
			result = result * PRIME + ($tointerwiki == null ? 43 : $tointerwiki.hashCode());
			return result;
		}
	}

	/** maps a title converted by the language converter */
	public static class Converted {
		private PageTitle from;
		private PageTitle to;

		public PageTitle getFrom() {
			return this.from;
		}

		public PageTitle getTo() {
			return this.to;
		}

		public void setFrom(PageTitle from) {
			this.from = from;
		}

		public void setTo(PageTitle to) {
			this.to = to;
		}

		@Override
		public String toString() {
			return "QueryResponse.Converted(from=" + this.getFrom() + ", to=" + this.getTo() + ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.Converted)) return false;
			QueryResponse.Converted other = (QueryResponse.Converted) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$from = this.getFrom();
			Object other$from = other.getFrom();
			if (this$from == null ? other$from != null : !this$from.equals(other$from))
				return false;
			Object this$to = this.getTo();
			Object other$to = other.getTo();
			if (this$to == null ? other$to != null : !this$to.equals(other$to)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.Converted;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $from = this.getFrom();
			result = result * PRIME + ($from == null ? 43 : $from.hashCode());
			Object $to = this.getTo();
			result = result * PRIME + ($to == null ? 43 : $to.hashCode());
			return result;
		}
	}

	/** one interwiki title from the request */
	public static class InterwikiTitle {
		private PageTitle title;
		private String iw;
		private String url;

		public PageTitle getTitle() {
			return this.title;
		}

		public String getIw() {
			return this.iw;
		}

		public String getUrl() {
			return this.url;
		}

		public void setTitle(PageTitle title) {
			this.title = title;
		}

		public void setIw(String iw) {
			this.iw = iw;
		}

		public void setUrl(String url) {
			this.url = url;
		}

		@Override
		public String toString() {
			return "QueryResponse.InterwikiTitle(title="
					+ this.getTitle()
					+ ", iw="
					+ this.getIw()
					+ ", url="
					+ this.getUrl()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.InterwikiTitle)) return false;
			QueryResponse.InterwikiTitle other = (QueryResponse.InterwikiTitle) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$title = this.getTitle();
			Object other$title = other.getTitle();
			if (this$title == null ? other$title != null : !this$title.equals(other$title))
				return false;
			Object this$iw = this.getIw();
			Object other$iw = other.getIw();
			if (this$iw == null ? other$iw != null : !this$iw.equals(other$iw)) return false;
			Object this$url = this.getUrl();
			Object other$url = other.getUrl();
			if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.InterwikiTitle;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $title = this.getTitle();
			result = result * PRIME + ($title == null ? 43 : $title.hashCode());
			Object $iw = this.getIw();
			result = result * PRIME + ($iw == null ? 43 : $iw.hashCode());
			Object $url = this.getUrl();
			result = result * PRIME + ($url == null ? 43 : $url.hashCode());
			return result;
		}
	}

	/** a revid that could not be found */
	public static class BadRevId {
		private Long revid;
		private Boolean missing;

		public Long getRevid() {
			return this.revid;
		}

		public Boolean getMissing() {
			return this.missing;
		}

		public void setRevid(Long revid) {
			this.revid = revid;
		}

		public void setMissing(Boolean missing) {
			this.missing = missing;
		}

		@Override
		public String toString() {
			return "QueryResponse.BadRevId(revid="
					+ this.getRevid()
					+ ", missing="
					+ this.getMissing()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof QueryResponse.BadRevId)) return false;
			QueryResponse.BadRevId other = (QueryResponse.BadRevId) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$revid = this.getRevid();
			Object other$revid = other.getRevid();
			if (this$revid == null ? other$revid != null : !this$revid.equals(other$revid))
				return false;
			Object this$missing = this.getMissing();
			Object other$missing = other.getMissing();
			if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof QueryResponse.BadRevId;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $revid = this.getRevid();
			result = result * PRIME + ($revid == null ? 43 : $revid.hashCode());
			Object $missing = this.getMissing();
			result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
			return result;
		}
	}

	@Nullable
	public List<Page> getPages() {
		return this.pages;
	}

	@Nullable
	public Map<String, String> getTokens() {
		return this.tokens;
	}

	@Nullable
	public List<User> getAllusers() {
		return this.allusers;
	}

	@Nullable
	public List<LogEvent> getLogevents() {
		return this.logevents;
	}

	@Nullable
	public List<RecentChange> getRecentchanges() {
		return this.recentchanges;
	}

	@Nullable
	public List<Page> getAllpages() {
		return this.allpages;
	}

	@Nullable
	public List<Page> getImageusage() {
		return this.imageusage;
	}

	@Nullable
	public QueryPage getQuerypage() {
		return this.querypage;
	}

	@Nullable
	public List<Normalized> getNormalized() {
		return this.normalized;
	}

	@Nullable
	public List<Redirect> getRedirects() {
		return this.redirects;
	}

	@Nullable
	public List<Converted> getConverted() {
		return this.converted;
	}

	@Nullable
	public List<InterwikiTitle> getInterwiki() {
		return this.interwiki;
	}

	@Nullable
	public List<BadRevId> getBadrevids() {
		return this.badrevids;
	}

	@Nullable
	public List<PageId> getPageids() {
		return this.pageids;
	}

	public void setPages(@Nullable List<Page> pages) {
		this.pages = pages;
	}

	public void setTokens(@Nullable Map<String, String> tokens) {
		this.tokens = tokens;
	}

	public void setAllusers(@Nullable List<User> allusers) {
		this.allusers = allusers;
	}

	public void setLogevents(@Nullable List<LogEvent> logevents) {
		this.logevents = logevents;
	}

	public void setRecentchanges(@Nullable List<RecentChange> recentchanges) {
		this.recentchanges = recentchanges;
	}

	public void setAllpages(@Nullable List<Page> allpages) {
		this.allpages = allpages;
	}

	public void setImageusage(@Nullable List<Page> imageusage) {
		this.imageusage = imageusage;
	}

	public void setQuerypage(@Nullable QueryPage querypage) {
		this.querypage = querypage;
	}

	public void setNormalized(@Nullable List<Normalized> normalized) {
		this.normalized = normalized;
	}

	public void setRedirects(@Nullable List<Redirect> redirects) {
		this.redirects = redirects;
	}

	public void setConverted(@Nullable List<Converted> converted) {
		this.converted = converted;
	}

	public void setInterwiki(@Nullable List<InterwikiTitle> interwiki) {
		this.interwiki = interwiki;
	}

	public void setBadrevids(@Nullable List<BadRevId> badrevids) {
		this.badrevids = badrevids;
	}

	public void setPageids(@Nullable List<PageId> pageids) {
		this.pageids = pageids;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof QueryResponse)) return false;
		QueryResponse other = (QueryResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$pages = this.getPages();
		Object other$pages = other.getPages();
		if (this$pages == null ? other$pages != null : !this$pages.equals(other$pages))
			return false;
		Object this$tokens = this.getTokens();
		Object other$tokens = other.getTokens();
		if (this$tokens == null ? other$tokens != null : !this$tokens.equals(other$tokens))
			return false;
		Object this$allusers = this.getAllusers();
		Object other$allusers = other.getAllusers();
		if (this$allusers == null ? other$allusers != null : !this$allusers.equals(other$allusers))
			return false;
		Object this$logevents = this.getLogevents();
		Object other$logevents = other.getLogevents();
		if (this$logevents == null
				? other$logevents != null
				: !this$logevents.equals(other$logevents)) return false;
		Object this$recentchanges = this.getRecentchanges();
		Object other$recentchanges = other.getRecentchanges();
		if (this$recentchanges == null
				? other$recentchanges != null
				: !this$recentchanges.equals(other$recentchanges)) return false;
		Object this$allpages = this.getAllpages();
		Object other$allpages = other.getAllpages();
		if (this$allpages == null ? other$allpages != null : !this$allpages.equals(other$allpages))
			return false;
		Object this$imageusage = this.getImageusage();
		Object other$imageusage = other.getImageusage();
		if (this$imageusage == null
				? other$imageusage != null
				: !this$imageusage.equals(other$imageusage)) return false;
		Object this$querypage = this.getQuerypage();
		Object other$querypage = other.getQuerypage();
		if (this$querypage == null
				? other$querypage != null
				: !this$querypage.equals(other$querypage)) return false;
		Object this$normalized = this.getNormalized();
		Object other$normalized = other.getNormalized();
		if (this$normalized == null
				? other$normalized != null
				: !this$normalized.equals(other$normalized)) return false;
		Object this$redirects = this.getRedirects();
		Object other$redirects = other.getRedirects();
		if (this$redirects == null
				? other$redirects != null
				: !this$redirects.equals(other$redirects)) return false;
		Object this$converted = this.getConverted();
		Object other$converted = other.getConverted();
		if (this$converted == null
				? other$converted != null
				: !this$converted.equals(other$converted)) return false;
		Object this$interwiki = this.getInterwiki();
		Object other$interwiki = other.getInterwiki();
		if (this$interwiki == null
				? other$interwiki != null
				: !this$interwiki.equals(other$interwiki)) return false;
		Object this$badrevids = this.getBadrevids();
		Object other$badrevids = other.getBadrevids();
		if (this$badrevids == null
				? other$badrevids != null
				: !this$badrevids.equals(other$badrevids)) return false;
		Object this$pageids = this.getPageids();
		Object other$pageids = other.getPageids();
		if (this$pageids == null ? other$pageids != null : !this$pageids.equals(other$pageids))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof QueryResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $pages = this.getPages();
		result = result * PRIME + ($pages == null ? 43 : $pages.hashCode());
		Object $tokens = this.getTokens();
		result = result * PRIME + ($tokens == null ? 43 : $tokens.hashCode());
		Object $allusers = this.getAllusers();
		result = result * PRIME + ($allusers == null ? 43 : $allusers.hashCode());
		Object $logevents = this.getLogevents();
		result = result * PRIME + ($logevents == null ? 43 : $logevents.hashCode());
		Object $recentchanges = this.getRecentchanges();
		result = result * PRIME + ($recentchanges == null ? 43 : $recentchanges.hashCode());
		Object $allpages = this.getAllpages();
		result = result * PRIME + ($allpages == null ? 43 : $allpages.hashCode());
		Object $imageusage = this.getImageusage();
		result = result * PRIME + ($imageusage == null ? 43 : $imageusage.hashCode());
		Object $querypage = this.getQuerypage();
		result = result * PRIME + ($querypage == null ? 43 : $querypage.hashCode());
		Object $normalized = this.getNormalized();
		result = result * PRIME + ($normalized == null ? 43 : $normalized.hashCode());
		Object $redirects = this.getRedirects();
		result = result * PRIME + ($redirects == null ? 43 : $redirects.hashCode());
		Object $converted = this.getConverted();
		result = result * PRIME + ($converted == null ? 43 : $converted.hashCode());
		Object $interwiki = this.getInterwiki();
		result = result * PRIME + ($interwiki == null ? 43 : $interwiki.hashCode());
		Object $badrevids = this.getBadrevids();
		result = result * PRIME + ($badrevids == null ? 43 : $badrevids.hashCode());
		Object $pageids = this.getPageids();
		result = result * PRIME + ($pageids == null ? 43 : $pageids.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "QueryResponse(super="
				+ super.toString()
				+ ", pages="
				+ this.getPages()
				+ ", tokens="
				+ this.getTokens()
				+ ", allusers="
				+ this.getAllusers()
				+ ", logevents="
				+ this.getLogevents()
				+ ", recentchanges="
				+ this.getRecentchanges()
				+ ", allpages="
				+ this.getAllpages()
				+ ", imageusage="
				+ this.getImageusage()
				+ ", querypage="
				+ this.getQuerypage()
				+ ", normalized="
				+ this.getNormalized()
				+ ", redirects="
				+ this.getRedirects()
				+ ", converted="
				+ this.getConverted()
				+ ", interwiki="
				+ this.getInterwiki()
				+ ", badrevids="
				+ this.getBadrevids()
				+ ", pageids="
				+ this.getPageids()
				+ ")";
	}
}
