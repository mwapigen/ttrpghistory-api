package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonUnwrapped;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRefFull;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import tools.jackson.databind.JsonNode;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Parsing_wikitext">action=parse</a>. See
 * <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiParse.php">includes/Api/ApiParse.php</a>.
 * Which fields are present depends on the requested {@code prop} values; unmodeled ones remain
 * available through {@link AnyJson#get(String)}.
 */
public class ParseResponse extends AnyJson implements ApiResponse {
	@JsonUnwrapped @Nullable private PageRefFull page;
	@Nullable private Long revid;
	@Nullable private String text;
	@Nullable private String wikitext;
	@Nullable private String psttext;
	@Nullable private String parsedsummary;

	/** page properties, e.g. {@code wikibase_item} or {@code page_image_free} */
	@Nullable private Map<String, String> properties;

	@Nullable private List<ParseCategory> categories;
	@Nullable private List<ParseLink> links;
	@Nullable private List<ParseLink> templates;
	@Nullable private List<ParseLangLink> langlinks;
	@Nullable private List<ParseIWLink> iwlinks;
	@Nullable private List<String> images;
	@Nullable private List<String> externallinks;
	@Nullable private List<ParseSection> sections;
	@Nullable private List<ParseHeadItem> headitems;
	@Nullable private String displaytitle;
	@Nullable private String subtitle;
	@Nullable private String headhtml;
	@Nullable private JsConfigVars jsconfigvars;
	@Nullable private String encodedjsconfigvars;
	@Nullable private Map<String, String> indicators;
	@Nullable private List<String> modules;
	@Nullable private List<String> modulescripts;
	@Nullable private List<String> modulestyles;
	@Nullable private JsonNode limitreportdata;
	@Nullable private String limitreporthtml;
	@Nullable private JsonNode tocdata;
	@Nullable private Boolean showtoc;
	@Nullable private List<String> parsewarnings;
	@Nullable private List<String> parsewarningshtml;
	@Nullable private String parsetree;
	@Nullable private String categorieshtml;
	@Nullable private Boolean textdeleted;
	@Nullable private Boolean textsuppressed;

	/** One category entry returned by {@code action=parse}. */
	public static class ParseCategory {
		@Nullable private String sortkey;
		private PageTitle category;
		@Nullable private Boolean hidden;
		@Nullable private Boolean missing;
		@Nullable private Boolean known;

		@Nullable
		public String getSortkey() {
			return this.sortkey;
		}

		public PageTitle getCategory() {
			return this.category;
		}

		@Nullable
		public Boolean getHidden() {
			return this.hidden;
		}

		@Nullable
		public Boolean getMissing() {
			return this.missing;
		}

		@Nullable
		public Boolean getKnown() {
			return this.known;
		}

		public void setSortkey(@Nullable String sortkey) {
			this.sortkey = sortkey;
		}

		public void setCategory(PageTitle category) {
			this.category = category;
		}

		public void setHidden(@Nullable Boolean hidden) {
			this.hidden = hidden;
		}

		public void setMissing(@Nullable Boolean missing) {
			this.missing = missing;
		}

		public void setKnown(@Nullable Boolean known) {
			this.known = known;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseCategory(sortkey="
					+ this.getSortkey()
					+ ", category="
					+ this.getCategory()
					+ ", hidden="
					+ this.getHidden()
					+ ", missing="
					+ this.getMissing()
					+ ", known="
					+ this.getKnown()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseCategory)) return false;
			ParseResponse.ParseCategory other = (ParseResponse.ParseCategory) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$hidden = this.getHidden();
			Object other$hidden = other.getHidden();
			if (this$hidden == null ? other$hidden != null : !this$hidden.equals(other$hidden))
				return false;
			Object this$missing = this.getMissing();
			Object other$missing = other.getMissing();
			if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
				return false;
			Object this$known = this.getKnown();
			Object other$known = other.getKnown();
			if (this$known == null ? other$known != null : !this$known.equals(other$known))
				return false;
			Object this$sortkey = this.getSortkey();
			Object other$sortkey = other.getSortkey();
			if (this$sortkey == null ? other$sortkey != null : !this$sortkey.equals(other$sortkey))
				return false;
			Object this$category = this.getCategory();
			Object other$category = other.getCategory();
			if (this$category == null
					? other$category != null
					: !this$category.equals(other$category)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseCategory;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $hidden = this.getHidden();
			result = result * PRIME + ($hidden == null ? 43 : $hidden.hashCode());
			Object $missing = this.getMissing();
			result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
			Object $known = this.getKnown();
			result = result * PRIME + ($known == null ? 43 : $known.hashCode());
			Object $sortkey = this.getSortkey();
			result = result * PRIME + ($sortkey == null ? 43 : $sortkey.hashCode());
			Object $category = this.getCategory();
			result = result * PRIME + ($category == null ? 43 : $category.hashCode());
			return result;
		}
	}

	/** One internal or template link returned by {@code action=parse}. */
	public static class ParseLink {
		@Nullable private NS ns;
		private PageTitle title;
		@Nullable private Boolean exists;

		@Nullable
		public NS getNs() {
			return this.ns;
		}

		public PageTitle getTitle() {
			return this.title;
		}

		@Nullable
		public Boolean getExists() {
			return this.exists;
		}

		public void setNs(@Nullable NS ns) {
			this.ns = ns;
		}

		public void setTitle(PageTitle title) {
			this.title = title;
		}

		public void setExists(@Nullable Boolean exists) {
			this.exists = exists;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseLink(ns="
					+ this.getNs()
					+ ", title="
					+ this.getTitle()
					+ ", exists="
					+ this.getExists()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseLink)) return false;
			ParseResponse.ParseLink other = (ParseResponse.ParseLink) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$exists = this.getExists();
			Object other$exists = other.getExists();
			if (this$exists == null ? other$exists != null : !this$exists.equals(other$exists))
				return false;
			Object this$ns = this.getNs();
			Object other$ns = other.getNs();
			if (this$ns == null ? other$ns != null : !this$ns.equals(other$ns)) return false;
			Object this$title = this.getTitle();
			Object other$title = other.getTitle();
			if (this$title == null ? other$title != null : !this$title.equals(other$title))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseLink;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $exists = this.getExists();
			result = result * PRIME + ($exists == null ? 43 : $exists.hashCode());
			Object $ns = this.getNs();
			result = result * PRIME + ($ns == null ? 43 : $ns.hashCode());
			Object $title = this.getTitle();
			result = result * PRIME + ($title == null ? 43 : $title.hashCode());
			return result;
		}
	}

	/** One language link returned by {@code action=parse}. */
	public static class ParseLangLink {
		private String lang;
		private String url;
		private String langname;
		private String autonym;
		private PageTitle title;

		public String getLang() {
			return this.lang;
		}

		public String getUrl() {
			return this.url;
		}

		public String getLangname() {
			return this.langname;
		}

		public String getAutonym() {
			return this.autonym;
		}

		public PageTitle getTitle() {
			return this.title;
		}

		public void setLang(String lang) {
			this.lang = lang;
		}

		public void setUrl(String url) {
			this.url = url;
		}

		public void setLangname(String langname) {
			this.langname = langname;
		}

		public void setAutonym(String autonym) {
			this.autonym = autonym;
		}

		public void setTitle(PageTitle title) {
			this.title = title;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseLangLink(lang="
					+ this.getLang()
					+ ", url="
					+ this.getUrl()
					+ ", langname="
					+ this.getLangname()
					+ ", autonym="
					+ this.getAutonym()
					+ ", title="
					+ this.getTitle()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseLangLink)) return false;
			ParseResponse.ParseLangLink other = (ParseResponse.ParseLangLink) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$lang = this.getLang();
			Object other$lang = other.getLang();
			if (this$lang == null ? other$lang != null : !this$lang.equals(other$lang))
				return false;
			Object this$url = this.getUrl();
			Object other$url = other.getUrl();
			if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
			Object this$langname = this.getLangname();
			Object other$langname = other.getLangname();
			if (this$langname == null
					? other$langname != null
					: !this$langname.equals(other$langname)) return false;
			Object this$autonym = this.getAutonym();
			Object other$autonym = other.getAutonym();
			if (this$autonym == null ? other$autonym != null : !this$autonym.equals(other$autonym))
				return false;
			Object this$title = this.getTitle();
			Object other$title = other.getTitle();
			if (this$title == null ? other$title != null : !this$title.equals(other$title))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseLangLink;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $lang = this.getLang();
			result = result * PRIME + ($lang == null ? 43 : $lang.hashCode());
			Object $url = this.getUrl();
			result = result * PRIME + ($url == null ? 43 : $url.hashCode());
			Object $langname = this.getLangname();
			result = result * PRIME + ($langname == null ? 43 : $langname.hashCode());
			Object $autonym = this.getAutonym();
			result = result * PRIME + ($autonym == null ? 43 : $autonym.hashCode());
			Object $title = this.getTitle();
			result = result * PRIME + ($title == null ? 43 : $title.hashCode());
			return result;
		}
	}

	/** One interwiki link returned by {@code action=parse}. */
	public static class ParseIWLink {
		private String prefix;
		private String url;
		private PageTitle title;

		public String getPrefix() {
			return this.prefix;
		}

		public String getUrl() {
			return this.url;
		}

		public PageTitle getTitle() {
			return this.title;
		}

		public void setPrefix(String prefix) {
			this.prefix = prefix;
		}

		public void setUrl(String url) {
			this.url = url;
		}

		public void setTitle(PageTitle title) {
			this.title = title;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseIWLink(prefix="
					+ this.getPrefix()
					+ ", url="
					+ this.getUrl()
					+ ", title="
					+ this.getTitle()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseIWLink)) return false;
			ParseResponse.ParseIWLink other = (ParseResponse.ParseIWLink) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$prefix = this.getPrefix();
			Object other$prefix = other.getPrefix();
			if (this$prefix == null ? other$prefix != null : !this$prefix.equals(other$prefix))
				return false;
			Object this$url = this.getUrl();
			Object other$url = other.getUrl();
			if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
			Object this$title = this.getTitle();
			Object other$title = other.getTitle();
			if (this$title == null ? other$title != null : !this$title.equals(other$title))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseIWLink;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $prefix = this.getPrefix();
			result = result * PRIME + ($prefix == null ? 43 : $prefix.hashCode());
			Object $url = this.getUrl();
			result = result * PRIME + ($url == null ? 43 : $url.hashCode());
			Object $title = this.getTitle();
			result = result * PRIME + ($title == null ? 43 : $title.hashCode());
			return result;
		}
	}

	/** One section entry returned by {@code action=parse}. */
	public static class ParseSection {
		private Integer toclevel;
		private Integer level;
		private String line;
		private String number;
		private String index;
		private Integer byteoffset;
		private String anchor;

		public Integer getToclevel() {
			return this.toclevel;
		}

		public Integer getLevel() {
			return this.level;
		}

		public String getLine() {
			return this.line;
		}

		public String getNumber() {
			return this.number;
		}

		public String getIndex() {
			return this.index;
		}

		public Integer getByteoffset() {
			return this.byteoffset;
		}

		public String getAnchor() {
			return this.anchor;
		}

		public void setToclevel(Integer toclevel) {
			this.toclevel = toclevel;
		}

		public void setLevel(Integer level) {
			this.level = level;
		}

		public void setLine(String line) {
			this.line = line;
		}

		public void setNumber(String number) {
			this.number = number;
		}

		public void setIndex(String index) {
			this.index = index;
		}

		public void setByteoffset(Integer byteoffset) {
			this.byteoffset = byteoffset;
		}

		public void setAnchor(String anchor) {
			this.anchor = anchor;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseSection(toclevel="
					+ this.getToclevel()
					+ ", level="
					+ this.getLevel()
					+ ", line="
					+ this.getLine()
					+ ", number="
					+ this.getNumber()
					+ ", index="
					+ this.getIndex()
					+ ", byteoffset="
					+ this.getByteoffset()
					+ ", anchor="
					+ this.getAnchor()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseSection)) return false;
			ParseResponse.ParseSection other = (ParseResponse.ParseSection) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$toclevel = this.getToclevel();
			Object other$toclevel = other.getToclevel();
			if (this$toclevel == null
					? other$toclevel != null
					: !this$toclevel.equals(other$toclevel)) return false;
			Object this$level = this.getLevel();
			Object other$level = other.getLevel();
			if (this$level == null ? other$level != null : !this$level.equals(other$level))
				return false;
			Object this$byteoffset = this.getByteoffset();
			Object other$byteoffset = other.getByteoffset();
			if (this$byteoffset == null
					? other$byteoffset != null
					: !this$byteoffset.equals(other$byteoffset)) return false;
			Object this$line = this.getLine();
			Object other$line = other.getLine();
			if (this$line == null ? other$line != null : !this$line.equals(other$line))
				return false;
			Object this$number = this.getNumber();
			Object other$number = other.getNumber();
			if (this$number == null ? other$number != null : !this$number.equals(other$number))
				return false;
			Object this$index = this.getIndex();
			Object other$index = other.getIndex();
			if (this$index == null ? other$index != null : !this$index.equals(other$index))
				return false;
			Object this$anchor = this.getAnchor();
			Object other$anchor = other.getAnchor();
			if (this$anchor == null ? other$anchor != null : !this$anchor.equals(other$anchor))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseSection;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $toclevel = this.getToclevel();
			result = result * PRIME + ($toclevel == null ? 43 : $toclevel.hashCode());
			Object $level = this.getLevel();
			result = result * PRIME + ($level == null ? 43 : $level.hashCode());
			Object $byteoffset = this.getByteoffset();
			result = result * PRIME + ($byteoffset == null ? 43 : $byteoffset.hashCode());
			Object $line = this.getLine();
			result = result * PRIME + ($line == null ? 43 : $line.hashCode());
			Object $number = this.getNumber();
			result = result * PRIME + ($number == null ? 43 : $number.hashCode());
			Object $index = this.getIndex();
			result = result * PRIME + ($index == null ? 43 : $index.hashCode());
			Object $anchor = this.getAnchor();
			result = result * PRIME + ($anchor == null ? 43 : $anchor.hashCode());
			return result;
		}
	}

	/** One head item entry returned by {@code action=parse}. */
	public static class ParseHeadItem {
		private String tag;
		private String content;

		public String getTag() {
			return this.tag;
		}

		public String getContent() {
			return this.content;
		}

		public void setTag(String tag) {
			this.tag = tag;
		}

		public void setContent(String content) {
			this.content = content;
		}

		@Override
		public String toString() {
			return "ParseResponse.ParseHeadItem(tag="
					+ this.getTag()
					+ ", content="
					+ this.getContent()
					+ ")";
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.ParseHeadItem)) return false;
			ParseResponse.ParseHeadItem other = (ParseResponse.ParseHeadItem) o;
			if (!other.canEqual((Object) this)) return false;
			Object this$tag = this.getTag();
			Object other$tag = other.getTag();
			if (this$tag == null ? other$tag != null : !this$tag.equals(other$tag)) return false;
			Object this$content = this.getContent();
			Object other$content = other.getContent();
			if (this$content == null ? other$content != null : !this$content.equals(other$content))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.ParseHeadItem;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			Object $tag = this.getTag();
			result = result * PRIME + ($tag == null ? 43 : $tag.hashCode());
			Object $content = this.getContent();
			result = result * PRIME + ($content == null ? 43 : $content.hashCode());
			return result;
		}
	}

	/** Common MediaWiki JS config variables; unknown keys remain in AnyJson. */
	public static class JsConfigVars extends AnyJson {
		@JsonProperty("wgPageName")
		@Nullable
		private String wgPageName;

		@JsonProperty("wgTitle")
		@Nullable
		private String wgTitle;

		@JsonProperty("wgNamespaceNumber")
		@Nullable
		private Integer wgNamespaceNumber;

		@JsonProperty("wgArticleId")
		@Nullable
		private Long wgArticleId;

		@JsonProperty("wgCurRevisionId")
		@Nullable
		private Long wgCurRevisionId;

		@JsonProperty("wgRevisionId")
		@Nullable
		private Long wgRevisionId;

		@JsonProperty("wgIsArticle")
		@Nullable
		private Boolean wgIsArticle;

		@JsonProperty("wgIsRedirect")
		@Nullable
		private Boolean wgIsRedirect;

		@JsonProperty("wgPageContentLanguage")
		@Nullable
		private String wgPageContentLanguage;

		@JsonProperty("wgPageContentModel")
		@Nullable
		private String wgPageContentModel;

		@JsonProperty("wgCanonicalNamespace")
		@Nullable
		private String wgCanonicalNamespace;

		@JsonProperty("wgAction")
		@Nullable
		private String wgAction;

		@JsonProperty("wgUserName")
		@Nullable
		private String wgUserName;

		@JsonProperty("wgUserGroups")
		@Nullable
		private List<String> wgUserGroups;

		@JsonProperty("wgCategories")
		@Nullable
		private List<String> wgCategories;

		@JsonProperty("wgServer")
		@Nullable
		private String wgServer;

		@JsonProperty("wgScriptPath")
		@Nullable
		private String wgScriptPath;

		@JsonProperty("wgSiteName")
		@Nullable
		private String wgSiteName;

		@JsonProperty("wgDBname")
		@Nullable
		private String wgDBname;

		@Nullable
		public String getWgPageName() {
			return this.wgPageName;
		}

		@Nullable
		public String getWgTitle() {
			return this.wgTitle;
		}

		@Nullable
		public Integer getWgNamespaceNumber() {
			return this.wgNamespaceNumber;
		}

		@Nullable
		public Long getWgArticleId() {
			return this.wgArticleId;
		}

		@Nullable
		public Long getWgCurRevisionId() {
			return this.wgCurRevisionId;
		}

		@Nullable
		public Long getWgRevisionId() {
			return this.wgRevisionId;
		}

		@Nullable
		public Boolean getWgIsArticle() {
			return this.wgIsArticle;
		}

		@Nullable
		public Boolean getWgIsRedirect() {
			return this.wgIsRedirect;
		}

		@Nullable
		public String getWgPageContentLanguage() {
			return this.wgPageContentLanguage;
		}

		@Nullable
		public String getWgPageContentModel() {
			return this.wgPageContentModel;
		}

		@Nullable
		public String getWgCanonicalNamespace() {
			return this.wgCanonicalNamespace;
		}

		@Nullable
		public String getWgAction() {
			return this.wgAction;
		}

		@Nullable
		public String getWgUserName() {
			return this.wgUserName;
		}

		@Nullable
		public List<String> getWgUserGroups() {
			return this.wgUserGroups;
		}

		@Nullable
		public List<String> getWgCategories() {
			return this.wgCategories;
		}

		@Nullable
		public String getWgServer() {
			return this.wgServer;
		}

		@Nullable
		public String getWgScriptPath() {
			return this.wgScriptPath;
		}

		@Nullable
		public String getWgSiteName() {
			return this.wgSiteName;
		}

		@Nullable
		public String getWgDBname() {
			return this.wgDBname;
		}

		public void setWgPageName(@Nullable String wgPageName) {
			this.wgPageName = wgPageName;
		}

		public void setWgTitle(@Nullable String wgTitle) {
			this.wgTitle = wgTitle;
		}

		public void setWgNamespaceNumber(@Nullable Integer wgNamespaceNumber) {
			this.wgNamespaceNumber = wgNamespaceNumber;
		}

		public void setWgArticleId(@Nullable Long wgArticleId) {
			this.wgArticleId = wgArticleId;
		}

		public void setWgCurRevisionId(@Nullable Long wgCurRevisionId) {
			this.wgCurRevisionId = wgCurRevisionId;
		}

		public void setWgRevisionId(@Nullable Long wgRevisionId) {
			this.wgRevisionId = wgRevisionId;
		}

		public void setWgIsArticle(@Nullable Boolean wgIsArticle) {
			this.wgIsArticle = wgIsArticle;
		}

		public void setWgIsRedirect(@Nullable Boolean wgIsRedirect) {
			this.wgIsRedirect = wgIsRedirect;
		}

		public void setWgPageContentLanguage(@Nullable String wgPageContentLanguage) {
			this.wgPageContentLanguage = wgPageContentLanguage;
		}

		public void setWgPageContentModel(@Nullable String wgPageContentModel) {
			this.wgPageContentModel = wgPageContentModel;
		}

		public void setWgCanonicalNamespace(@Nullable String wgCanonicalNamespace) {
			this.wgCanonicalNamespace = wgCanonicalNamespace;
		}

		public void setWgAction(@Nullable String wgAction) {
			this.wgAction = wgAction;
		}

		public void setWgUserName(@Nullable String wgUserName) {
			this.wgUserName = wgUserName;
		}

		public void setWgUserGroups(@Nullable List<String> wgUserGroups) {
			this.wgUserGroups = wgUserGroups;
		}

		public void setWgCategories(@Nullable List<String> wgCategories) {
			this.wgCategories = wgCategories;
		}

		public void setWgServer(@Nullable String wgServer) {
			this.wgServer = wgServer;
		}

		public void setWgScriptPath(@Nullable String wgScriptPath) {
			this.wgScriptPath = wgScriptPath;
		}

		public void setWgSiteName(@Nullable String wgSiteName) {
			this.wgSiteName = wgSiteName;
		}

		public void setWgDBname(@Nullable String wgDBname) {
			this.wgDBname = wgDBname;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ParseResponse.JsConfigVars)) return false;
			ParseResponse.JsConfigVars other = (ParseResponse.JsConfigVars) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$wgNamespaceNumber = this.getWgNamespaceNumber();
			Object other$wgNamespaceNumber = other.getWgNamespaceNumber();
			if (this$wgNamespaceNumber == null
					? other$wgNamespaceNumber != null
					: !this$wgNamespaceNumber.equals(other$wgNamespaceNumber)) return false;
			Object this$wgArticleId = this.getWgArticleId();
			Object other$wgArticleId = other.getWgArticleId();
			if (this$wgArticleId == null
					? other$wgArticleId != null
					: !this$wgArticleId.equals(other$wgArticleId)) return false;
			Object this$wgCurRevisionId = this.getWgCurRevisionId();
			Object other$wgCurRevisionId = other.getWgCurRevisionId();
			if (this$wgCurRevisionId == null
					? other$wgCurRevisionId != null
					: !this$wgCurRevisionId.equals(other$wgCurRevisionId)) return false;
			Object this$wgRevisionId = this.getWgRevisionId();
			Object other$wgRevisionId = other.getWgRevisionId();
			if (this$wgRevisionId == null
					? other$wgRevisionId != null
					: !this$wgRevisionId.equals(other$wgRevisionId)) return false;
			Object this$wgIsArticle = this.getWgIsArticle();
			Object other$wgIsArticle = other.getWgIsArticle();
			if (this$wgIsArticle == null
					? other$wgIsArticle != null
					: !this$wgIsArticle.equals(other$wgIsArticle)) return false;
			Object this$wgIsRedirect = this.getWgIsRedirect();
			Object other$wgIsRedirect = other.getWgIsRedirect();
			if (this$wgIsRedirect == null
					? other$wgIsRedirect != null
					: !this$wgIsRedirect.equals(other$wgIsRedirect)) return false;
			Object this$wgPageName = this.getWgPageName();
			Object other$wgPageName = other.getWgPageName();
			if (this$wgPageName == null
					? other$wgPageName != null
					: !this$wgPageName.equals(other$wgPageName)) return false;
			Object this$wgTitle = this.getWgTitle();
			Object other$wgTitle = other.getWgTitle();
			if (this$wgTitle == null ? other$wgTitle != null : !this$wgTitle.equals(other$wgTitle))
				return false;
			Object this$wgPageContentLanguage = this.getWgPageContentLanguage();
			Object other$wgPageContentLanguage = other.getWgPageContentLanguage();
			if (this$wgPageContentLanguage == null
					? other$wgPageContentLanguage != null
					: !this$wgPageContentLanguage.equals(other$wgPageContentLanguage)) return false;
			Object this$wgPageContentModel = this.getWgPageContentModel();
			Object other$wgPageContentModel = other.getWgPageContentModel();
			if (this$wgPageContentModel == null
					? other$wgPageContentModel != null
					: !this$wgPageContentModel.equals(other$wgPageContentModel)) return false;
			Object this$wgCanonicalNamespace = this.getWgCanonicalNamespace();
			Object other$wgCanonicalNamespace = other.getWgCanonicalNamespace();
			if (this$wgCanonicalNamespace == null
					? other$wgCanonicalNamespace != null
					: !this$wgCanonicalNamespace.equals(other$wgCanonicalNamespace)) return false;
			Object this$wgAction = this.getWgAction();
			Object other$wgAction = other.getWgAction();
			if (this$wgAction == null
					? other$wgAction != null
					: !this$wgAction.equals(other$wgAction)) return false;
			Object this$wgUserName = this.getWgUserName();
			Object other$wgUserName = other.getWgUserName();
			if (this$wgUserName == null
					? other$wgUserName != null
					: !this$wgUserName.equals(other$wgUserName)) return false;
			Object this$wgUserGroups = this.getWgUserGroups();
			Object other$wgUserGroups = other.getWgUserGroups();
			if (this$wgUserGroups == null
					? other$wgUserGroups != null
					: !this$wgUserGroups.equals(other$wgUserGroups)) return false;
			Object this$wgCategories = this.getWgCategories();
			Object other$wgCategories = other.getWgCategories();
			if (this$wgCategories == null
					? other$wgCategories != null
					: !this$wgCategories.equals(other$wgCategories)) return false;
			Object this$wgServer = this.getWgServer();
			Object other$wgServer = other.getWgServer();
			if (this$wgServer == null
					? other$wgServer != null
					: !this$wgServer.equals(other$wgServer)) return false;
			Object this$wgScriptPath = this.getWgScriptPath();
			Object other$wgScriptPath = other.getWgScriptPath();
			if (this$wgScriptPath == null
					? other$wgScriptPath != null
					: !this$wgScriptPath.equals(other$wgScriptPath)) return false;
			Object this$wgSiteName = this.getWgSiteName();
			Object other$wgSiteName = other.getWgSiteName();
			if (this$wgSiteName == null
					? other$wgSiteName != null
					: !this$wgSiteName.equals(other$wgSiteName)) return false;
			Object this$wgDBname = this.getWgDBname();
			Object other$wgDBname = other.getWgDBname();
			if (this$wgDBname == null
					? other$wgDBname != null
					: !this$wgDBname.equals(other$wgDBname)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ParseResponse.JsConfigVars;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $wgNamespaceNumber = this.getWgNamespaceNumber();
			result =
					result * PRIME
							+ ($wgNamespaceNumber == null ? 43 : $wgNamespaceNumber.hashCode());
			Object $wgArticleId = this.getWgArticleId();
			result = result * PRIME + ($wgArticleId == null ? 43 : $wgArticleId.hashCode());
			Object $wgCurRevisionId = this.getWgCurRevisionId();
			result = result * PRIME + ($wgCurRevisionId == null ? 43 : $wgCurRevisionId.hashCode());
			Object $wgRevisionId = this.getWgRevisionId();
			result = result * PRIME + ($wgRevisionId == null ? 43 : $wgRevisionId.hashCode());
			Object $wgIsArticle = this.getWgIsArticle();
			result = result * PRIME + ($wgIsArticle == null ? 43 : $wgIsArticle.hashCode());
			Object $wgIsRedirect = this.getWgIsRedirect();
			result = result * PRIME + ($wgIsRedirect == null ? 43 : $wgIsRedirect.hashCode());
			Object $wgPageName = this.getWgPageName();
			result = result * PRIME + ($wgPageName == null ? 43 : $wgPageName.hashCode());
			Object $wgTitle = this.getWgTitle();
			result = result * PRIME + ($wgTitle == null ? 43 : $wgTitle.hashCode());
			Object $wgPageContentLanguage = this.getWgPageContentLanguage();
			result =
					result * PRIME
							+ ($wgPageContentLanguage == null
									? 43
									: $wgPageContentLanguage.hashCode());
			Object $wgPageContentModel = this.getWgPageContentModel();
			result =
					result * PRIME
							+ ($wgPageContentModel == null ? 43 : $wgPageContentModel.hashCode());
			Object $wgCanonicalNamespace = this.getWgCanonicalNamespace();
			result =
					result * PRIME
							+ ($wgCanonicalNamespace == null
									? 43
									: $wgCanonicalNamespace.hashCode());
			Object $wgAction = this.getWgAction();
			result = result * PRIME + ($wgAction == null ? 43 : $wgAction.hashCode());
			Object $wgUserName = this.getWgUserName();
			result = result * PRIME + ($wgUserName == null ? 43 : $wgUserName.hashCode());
			Object $wgUserGroups = this.getWgUserGroups();
			result = result * PRIME + ($wgUserGroups == null ? 43 : $wgUserGroups.hashCode());
			Object $wgCategories = this.getWgCategories();
			result = result * PRIME + ($wgCategories == null ? 43 : $wgCategories.hashCode());
			Object $wgServer = this.getWgServer();
			result = result * PRIME + ($wgServer == null ? 43 : $wgServer.hashCode());
			Object $wgScriptPath = this.getWgScriptPath();
			result = result * PRIME + ($wgScriptPath == null ? 43 : $wgScriptPath.hashCode());
			Object $wgSiteName = this.getWgSiteName();
			result = result * PRIME + ($wgSiteName == null ? 43 : $wgSiteName.hashCode());
			Object $wgDBname = this.getWgDBname();
			result = result * PRIME + ($wgDBname == null ? 43 : $wgDBname.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "ParseResponse.JsConfigVars(super="
					+ super.toString()
					+ ", wgPageName="
					+ this.getWgPageName()
					+ ", wgTitle="
					+ this.getWgTitle()
					+ ", wgNamespaceNumber="
					+ this.getWgNamespaceNumber()
					+ ", wgArticleId="
					+ this.getWgArticleId()
					+ ", wgCurRevisionId="
					+ this.getWgCurRevisionId()
					+ ", wgRevisionId="
					+ this.getWgRevisionId()
					+ ", wgIsArticle="
					+ this.getWgIsArticle()
					+ ", wgIsRedirect="
					+ this.getWgIsRedirect()
					+ ", wgPageContentLanguage="
					+ this.getWgPageContentLanguage()
					+ ", wgPageContentModel="
					+ this.getWgPageContentModel()
					+ ", wgCanonicalNamespace="
					+ this.getWgCanonicalNamespace()
					+ ", wgAction="
					+ this.getWgAction()
					+ ", wgUserName="
					+ this.getWgUserName()
					+ ", wgUserGroups="
					+ this.getWgUserGroups()
					+ ", wgCategories="
					+ this.getWgCategories()
					+ ", wgServer="
					+ this.getWgServer()
					+ ", wgScriptPath="
					+ this.getWgScriptPath()
					+ ", wgSiteName="
					+ this.getWgSiteName()
					+ ", wgDBname="
					+ this.getWgDBname()
					+ ")";
		}
	}

	@Nullable
	public PageRefFull getPage() {
		return this.page;
	}

	@Nullable
	public Long getRevid() {
		return this.revid;
	}

	@Nullable
	public String getText() {
		return this.text;
	}

	@Nullable
	public String getWikitext() {
		return this.wikitext;
	}

	@Nullable
	public String getPsttext() {
		return this.psttext;
	}

	@Nullable
	public String getParsedsummary() {
		return this.parsedsummary;
	}

	/** page properties, e.g. {@code wikibase_item} or {@code page_image_free} */
	@Nullable
	public Map<String, String> getProperties() {
		return this.properties;
	}

	@Nullable
	public List<ParseCategory> getCategories() {
		return this.categories;
	}

	@Nullable
	public List<ParseLink> getLinks() {
		return this.links;
	}

	@Nullable
	public List<ParseLink> getTemplates() {
		return this.templates;
	}

	@Nullable
	public List<ParseLangLink> getLanglinks() {
		return this.langlinks;
	}

	@Nullable
	public List<ParseIWLink> getIwlinks() {
		return this.iwlinks;
	}

	@Nullable
	public List<String> getImages() {
		return this.images;
	}

	@Nullable
	public List<String> getExternallinks() {
		return this.externallinks;
	}

	@Nullable
	public List<ParseSection> getSections() {
		return this.sections;
	}

	@Nullable
	public List<ParseHeadItem> getHeaditems() {
		return this.headitems;
	}

	@Nullable
	public String getDisplaytitle() {
		return this.displaytitle;
	}

	@Nullable
	public String getSubtitle() {
		return this.subtitle;
	}

	@Nullable
	public String getHeadhtml() {
		return this.headhtml;
	}

	@Nullable
	public JsConfigVars getJsconfigvars() {
		return this.jsconfigvars;
	}

	@Nullable
	public String getEncodedjsconfigvars() {
		return this.encodedjsconfigvars;
	}

	@Nullable
	public Map<String, String> getIndicators() {
		return this.indicators;
	}

	@Nullable
	public List<String> getModules() {
		return this.modules;
	}

	@Nullable
	public List<String> getModulescripts() {
		return this.modulescripts;
	}

	@Nullable
	public List<String> getModulestyles() {
		return this.modulestyles;
	}

	@Nullable
	public JsonNode getLimitreportdata() {
		return this.limitreportdata;
	}

	@Nullable
	public String getLimitreporthtml() {
		return this.limitreporthtml;
	}

	@Nullable
	public JsonNode getTocdata() {
		return this.tocdata;
	}

	@Nullable
	public Boolean getShowtoc() {
		return this.showtoc;
	}

	@Nullable
	public List<String> getParsewarnings() {
		return this.parsewarnings;
	}

	@Nullable
	public List<String> getParsewarningshtml() {
		return this.parsewarningshtml;
	}

	@Nullable
	public String getParsetree() {
		return this.parsetree;
	}

	@Nullable
	public String getCategorieshtml() {
		return this.categorieshtml;
	}

	@Nullable
	public Boolean getTextdeleted() {
		return this.textdeleted;
	}

	@Nullable
	public Boolean getTextsuppressed() {
		return this.textsuppressed;
	}

	public void setPage(@Nullable PageRefFull page) {
		this.page = page;
	}

	public void setRevid(@Nullable Long revid) {
		this.revid = revid;
	}

	public void setText(@Nullable String text) {
		this.text = text;
	}

	public void setWikitext(@Nullable String wikitext) {
		this.wikitext = wikitext;
	}

	public void setPsttext(@Nullable String psttext) {
		this.psttext = psttext;
	}

	public void setParsedsummary(@Nullable String parsedsummary) {
		this.parsedsummary = parsedsummary;
	}

	/** page properties, e.g. {@code wikibase_item} or {@code page_image_free} */
	public void setProperties(@Nullable Map<String, String> properties) {
		this.properties = properties;
	}

	public void setCategories(@Nullable List<ParseCategory> categories) {
		this.categories = categories;
	}

	public void setLinks(@Nullable List<ParseLink> links) {
		this.links = links;
	}

	public void setTemplates(@Nullable List<ParseLink> templates) {
		this.templates = templates;
	}

	public void setLanglinks(@Nullable List<ParseLangLink> langlinks) {
		this.langlinks = langlinks;
	}

	public void setIwlinks(@Nullable List<ParseIWLink> iwlinks) {
		this.iwlinks = iwlinks;
	}

	public void setImages(@Nullable List<String> images) {
		this.images = images;
	}

	public void setExternallinks(@Nullable List<String> externallinks) {
		this.externallinks = externallinks;
	}

	public void setSections(@Nullable List<ParseSection> sections) {
		this.sections = sections;
	}

	public void setHeaditems(@Nullable List<ParseHeadItem> headitems) {
		this.headitems = headitems;
	}

	public void setDisplaytitle(@Nullable String displaytitle) {
		this.displaytitle = displaytitle;
	}

	public void setSubtitle(@Nullable String subtitle) {
		this.subtitle = subtitle;
	}

	public void setHeadhtml(@Nullable String headhtml) {
		this.headhtml = headhtml;
	}

	public void setJsconfigvars(@Nullable JsConfigVars jsconfigvars) {
		this.jsconfigvars = jsconfigvars;
	}

	public void setEncodedjsconfigvars(@Nullable String encodedjsconfigvars) {
		this.encodedjsconfigvars = encodedjsconfigvars;
	}

	public void setIndicators(@Nullable Map<String, String> indicators) {
		this.indicators = indicators;
	}

	public void setModules(@Nullable List<String> modules) {
		this.modules = modules;
	}

	public void setModulescripts(@Nullable List<String> modulescripts) {
		this.modulescripts = modulescripts;
	}

	public void setModulestyles(@Nullable List<String> modulestyles) {
		this.modulestyles = modulestyles;
	}

	public void setLimitreportdata(@Nullable JsonNode limitreportdata) {
		this.limitreportdata = limitreportdata;
	}

	public void setLimitreporthtml(@Nullable String limitreporthtml) {
		this.limitreporthtml = limitreporthtml;
	}

	public void setTocdata(@Nullable JsonNode tocdata) {
		this.tocdata = tocdata;
	}

	public void setShowtoc(@Nullable Boolean showtoc) {
		this.showtoc = showtoc;
	}

	public void setParsewarnings(@Nullable List<String> parsewarnings) {
		this.parsewarnings = parsewarnings;
	}

	public void setParsewarningshtml(@Nullable List<String> parsewarningshtml) {
		this.parsewarningshtml = parsewarningshtml;
	}

	public void setParsetree(@Nullable String parsetree) {
		this.parsetree = parsetree;
	}

	public void setCategorieshtml(@Nullable String categorieshtml) {
		this.categorieshtml = categorieshtml;
	}

	public void setTextdeleted(@Nullable Boolean textdeleted) {
		this.textdeleted = textdeleted;
	}

	public void setTextsuppressed(@Nullable Boolean textsuppressed) {
		this.textsuppressed = textsuppressed;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof ParseResponse)) return false;
		ParseResponse other = (ParseResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$revid = this.getRevid();
		Object other$revid = other.getRevid();
		if (this$revid == null ? other$revid != null : !this$revid.equals(other$revid))
			return false;
		Object this$showtoc = this.getShowtoc();
		Object other$showtoc = other.getShowtoc();
		if (this$showtoc == null ? other$showtoc != null : !this$showtoc.equals(other$showtoc))
			return false;
		Object this$textdeleted = this.getTextdeleted();
		Object other$textdeleted = other.getTextdeleted();
		if (this$textdeleted == null
				? other$textdeleted != null
				: !this$textdeleted.equals(other$textdeleted)) return false;
		Object this$textsuppressed = this.getTextsuppressed();
		Object other$textsuppressed = other.getTextsuppressed();
		if (this$textsuppressed == null
				? other$textsuppressed != null
				: !this$textsuppressed.equals(other$textsuppressed)) return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$text = this.getText();
		Object other$text = other.getText();
		if (this$text == null ? other$text != null : !this$text.equals(other$text)) return false;
		Object this$wikitext = this.getWikitext();
		Object other$wikitext = other.getWikitext();
		if (this$wikitext == null ? other$wikitext != null : !this$wikitext.equals(other$wikitext))
			return false;
		Object this$psttext = this.getPsttext();
		Object other$psttext = other.getPsttext();
		if (this$psttext == null ? other$psttext != null : !this$psttext.equals(other$psttext))
			return false;
		Object this$parsedsummary = this.getParsedsummary();
		Object other$parsedsummary = other.getParsedsummary();
		if (this$parsedsummary == null
				? other$parsedsummary != null
				: !this$parsedsummary.equals(other$parsedsummary)) return false;
		Object this$properties = this.getProperties();
		Object other$properties = other.getProperties();
		if (this$properties == null
				? other$properties != null
				: !this$properties.equals(other$properties)) return false;
		Object this$categories = this.getCategories();
		Object other$categories = other.getCategories();
		if (this$categories == null
				? other$categories != null
				: !this$categories.equals(other$categories)) return false;
		Object this$links = this.getLinks();
		Object other$links = other.getLinks();
		if (this$links == null ? other$links != null : !this$links.equals(other$links))
			return false;
		Object this$templates = this.getTemplates();
		Object other$templates = other.getTemplates();
		if (this$templates == null
				? other$templates != null
				: !this$templates.equals(other$templates)) return false;
		Object this$langlinks = this.getLanglinks();
		Object other$langlinks = other.getLanglinks();
		if (this$langlinks == null
				? other$langlinks != null
				: !this$langlinks.equals(other$langlinks)) return false;
		Object this$iwlinks = this.getIwlinks();
		Object other$iwlinks = other.getIwlinks();
		if (this$iwlinks == null ? other$iwlinks != null : !this$iwlinks.equals(other$iwlinks))
			return false;
		Object this$images = this.getImages();
		Object other$images = other.getImages();
		if (this$images == null ? other$images != null : !this$images.equals(other$images))
			return false;
		Object this$externallinks = this.getExternallinks();
		Object other$externallinks = other.getExternallinks();
		if (this$externallinks == null
				? other$externallinks != null
				: !this$externallinks.equals(other$externallinks)) return false;
		Object this$sections = this.getSections();
		Object other$sections = other.getSections();
		if (this$sections == null ? other$sections != null : !this$sections.equals(other$sections))
			return false;
		Object this$headitems = this.getHeaditems();
		Object other$headitems = other.getHeaditems();
		if (this$headitems == null
				? other$headitems != null
				: !this$headitems.equals(other$headitems)) return false;
		Object this$displaytitle = this.getDisplaytitle();
		Object other$displaytitle = other.getDisplaytitle();
		if (this$displaytitle == null
				? other$displaytitle != null
				: !this$displaytitle.equals(other$displaytitle)) return false;
		Object this$subtitle = this.getSubtitle();
		Object other$subtitle = other.getSubtitle();
		if (this$subtitle == null ? other$subtitle != null : !this$subtitle.equals(other$subtitle))
			return false;
		Object this$headhtml = this.getHeadhtml();
		Object other$headhtml = other.getHeadhtml();
		if (this$headhtml == null ? other$headhtml != null : !this$headhtml.equals(other$headhtml))
			return false;
		Object this$jsconfigvars = this.getJsconfigvars();
		Object other$jsconfigvars = other.getJsconfigvars();
		if (this$jsconfigvars == null
				? other$jsconfigvars != null
				: !this$jsconfigvars.equals(other$jsconfigvars)) return false;
		Object this$encodedjsconfigvars = this.getEncodedjsconfigvars();
		Object other$encodedjsconfigvars = other.getEncodedjsconfigvars();
		if (this$encodedjsconfigvars == null
				? other$encodedjsconfigvars != null
				: !this$encodedjsconfigvars.equals(other$encodedjsconfigvars)) return false;
		Object this$indicators = this.getIndicators();
		Object other$indicators = other.getIndicators();
		if (this$indicators == null
				? other$indicators != null
				: !this$indicators.equals(other$indicators)) return false;
		Object this$modules = this.getModules();
		Object other$modules = other.getModules();
		if (this$modules == null ? other$modules != null : !this$modules.equals(other$modules))
			return false;
		Object this$modulescripts = this.getModulescripts();
		Object other$modulescripts = other.getModulescripts();
		if (this$modulescripts == null
				? other$modulescripts != null
				: !this$modulescripts.equals(other$modulescripts)) return false;
		Object this$modulestyles = this.getModulestyles();
		Object other$modulestyles = other.getModulestyles();
		if (this$modulestyles == null
				? other$modulestyles != null
				: !this$modulestyles.equals(other$modulestyles)) return false;
		Object this$limitreportdata = this.getLimitreportdata();
		Object other$limitreportdata = other.getLimitreportdata();
		if (this$limitreportdata == null
				? other$limitreportdata != null
				: !this$limitreportdata.equals(other$limitreportdata)) return false;
		Object this$limitreporthtml = this.getLimitreporthtml();
		Object other$limitreporthtml = other.getLimitreporthtml();
		if (this$limitreporthtml == null
				? other$limitreporthtml != null
				: !this$limitreporthtml.equals(other$limitreporthtml)) return false;
		Object this$tocdata = this.getTocdata();
		Object other$tocdata = other.getTocdata();
		if (this$tocdata == null ? other$tocdata != null : !this$tocdata.equals(other$tocdata))
			return false;
		Object this$parsewarnings = this.getParsewarnings();
		Object other$parsewarnings = other.getParsewarnings();
		if (this$parsewarnings == null
				? other$parsewarnings != null
				: !this$parsewarnings.equals(other$parsewarnings)) return false;
		Object this$parsewarningshtml = this.getParsewarningshtml();
		Object other$parsewarningshtml = other.getParsewarningshtml();
		if (this$parsewarningshtml == null
				? other$parsewarningshtml != null
				: !this$parsewarningshtml.equals(other$parsewarningshtml)) return false;
		Object this$parsetree = this.getParsetree();
		Object other$parsetree = other.getParsetree();
		if (this$parsetree == null
				? other$parsetree != null
				: !this$parsetree.equals(other$parsetree)) return false;
		Object this$categorieshtml = this.getCategorieshtml();
		Object other$categorieshtml = other.getCategorieshtml();
		if (this$categorieshtml == null
				? other$categorieshtml != null
				: !this$categorieshtml.equals(other$categorieshtml)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof ParseResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $revid = this.getRevid();
		result = result * PRIME + ($revid == null ? 43 : $revid.hashCode());
		Object $showtoc = this.getShowtoc();
		result = result * PRIME + ($showtoc == null ? 43 : $showtoc.hashCode());
		Object $textdeleted = this.getTextdeleted();
		result = result * PRIME + ($textdeleted == null ? 43 : $textdeleted.hashCode());
		Object $textsuppressed = this.getTextsuppressed();
		result = result * PRIME + ($textsuppressed == null ? 43 : $textsuppressed.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $text = this.getText();
		result = result * PRIME + ($text == null ? 43 : $text.hashCode());
		Object $wikitext = this.getWikitext();
		result = result * PRIME + ($wikitext == null ? 43 : $wikitext.hashCode());
		Object $psttext = this.getPsttext();
		result = result * PRIME + ($psttext == null ? 43 : $psttext.hashCode());
		Object $parsedsummary = this.getParsedsummary();
		result = result * PRIME + ($parsedsummary == null ? 43 : $parsedsummary.hashCode());
		Object $properties = this.getProperties();
		result = result * PRIME + ($properties == null ? 43 : $properties.hashCode());
		Object $categories = this.getCategories();
		result = result * PRIME + ($categories == null ? 43 : $categories.hashCode());
		Object $links = this.getLinks();
		result = result * PRIME + ($links == null ? 43 : $links.hashCode());
		Object $templates = this.getTemplates();
		result = result * PRIME + ($templates == null ? 43 : $templates.hashCode());
		Object $langlinks = this.getLanglinks();
		result = result * PRIME + ($langlinks == null ? 43 : $langlinks.hashCode());
		Object $iwlinks = this.getIwlinks();
		result = result * PRIME + ($iwlinks == null ? 43 : $iwlinks.hashCode());
		Object $images = this.getImages();
		result = result * PRIME + ($images == null ? 43 : $images.hashCode());
		Object $externallinks = this.getExternallinks();
		result = result * PRIME + ($externallinks == null ? 43 : $externallinks.hashCode());
		Object $sections = this.getSections();
		result = result * PRIME + ($sections == null ? 43 : $sections.hashCode());
		Object $headitems = this.getHeaditems();
		result = result * PRIME + ($headitems == null ? 43 : $headitems.hashCode());
		Object $displaytitle = this.getDisplaytitle();
		result = result * PRIME + ($displaytitle == null ? 43 : $displaytitle.hashCode());
		Object $subtitle = this.getSubtitle();
		result = result * PRIME + ($subtitle == null ? 43 : $subtitle.hashCode());
		Object $headhtml = this.getHeadhtml();
		result = result * PRIME + ($headhtml == null ? 43 : $headhtml.hashCode());
		Object $jsconfigvars = this.getJsconfigvars();
		result = result * PRIME + ($jsconfigvars == null ? 43 : $jsconfigvars.hashCode());
		Object $encodedjsconfigvars = this.getEncodedjsconfigvars();
		result =
				result * PRIME
						+ ($encodedjsconfigvars == null ? 43 : $encodedjsconfigvars.hashCode());
		Object $indicators = this.getIndicators();
		result = result * PRIME + ($indicators == null ? 43 : $indicators.hashCode());
		Object $modules = this.getModules();
		result = result * PRIME + ($modules == null ? 43 : $modules.hashCode());
		Object $modulescripts = this.getModulescripts();
		result = result * PRIME + ($modulescripts == null ? 43 : $modulescripts.hashCode());
		Object $modulestyles = this.getModulestyles();
		result = result * PRIME + ($modulestyles == null ? 43 : $modulestyles.hashCode());
		Object $limitreportdata = this.getLimitreportdata();
		result = result * PRIME + ($limitreportdata == null ? 43 : $limitreportdata.hashCode());
		Object $limitreporthtml = this.getLimitreporthtml();
		result = result * PRIME + ($limitreporthtml == null ? 43 : $limitreporthtml.hashCode());
		Object $tocdata = this.getTocdata();
		result = result * PRIME + ($tocdata == null ? 43 : $tocdata.hashCode());
		Object $parsewarnings = this.getParsewarnings();
		result = result * PRIME + ($parsewarnings == null ? 43 : $parsewarnings.hashCode());
		Object $parsewarningshtml = this.getParsewarningshtml();
		result = result * PRIME + ($parsewarningshtml == null ? 43 : $parsewarningshtml.hashCode());
		Object $parsetree = this.getParsetree();
		result = result * PRIME + ($parsetree == null ? 43 : $parsetree.hashCode());
		Object $categorieshtml = this.getCategorieshtml();
		result = result * PRIME + ($categorieshtml == null ? 43 : $categorieshtml.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "ParseResponse(super="
				+ super.toString()
				+ ", page="
				+ this.getPage()
				+ ", revid="
				+ this.getRevid()
				+ ", text="
				+ this.getText()
				+ ", wikitext="
				+ this.getWikitext()
				+ ", psttext="
				+ this.getPsttext()
				+ ", parsedsummary="
				+ this.getParsedsummary()
				+ ", properties="
				+ this.getProperties()
				+ ", categories="
				+ this.getCategories()
				+ ", links="
				+ this.getLinks()
				+ ", templates="
				+ this.getTemplates()
				+ ", langlinks="
				+ this.getLanglinks()
				+ ", iwlinks="
				+ this.getIwlinks()
				+ ", images="
				+ this.getImages()
				+ ", externallinks="
				+ this.getExternallinks()
				+ ", sections="
				+ this.getSections()
				+ ", headitems="
				+ this.getHeaditems()
				+ ", displaytitle="
				+ this.getDisplaytitle()
				+ ", subtitle="
				+ this.getSubtitle()
				+ ", headhtml="
				+ this.getHeadhtml()
				+ ", jsconfigvars="
				+ this.getJsconfigvars()
				+ ", encodedjsconfigvars="
				+ this.getEncodedjsconfigvars()
				+ ", indicators="
				+ this.getIndicators()
				+ ", modules="
				+ this.getModules()
				+ ", modulescripts="
				+ this.getModulescripts()
				+ ", modulestyles="
				+ this.getModulestyles()
				+ ", limitreportdata="
				+ this.getLimitreportdata()
				+ ", limitreporthtml="
				+ this.getLimitreporthtml()
				+ ", tocdata="
				+ this.getTocdata()
				+ ", showtoc="
				+ this.getShowtoc()
				+ ", parsewarnings="
				+ this.getParsewarnings()
				+ ", parsewarningshtml="
				+ this.getParsewarningshtml()
				+ ", parsetree="
				+ this.getParsetree()
				+ ", categorieshtml="
				+ this.getCategorieshtml()
				+ ", textdeleted="
				+ this.getTextdeleted()
				+ ", textsuppressed="
				+ this.getTextsuppressed()
				+ ")";
	}
}
