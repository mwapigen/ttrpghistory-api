package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCategories;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCategoryinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCirrusbuilddoc;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCirruscompsuggestbuilddoc;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCirrusdoc;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryContributors;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryDeletedrevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryDuplicatefiles;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryExtlinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryExtracts;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryFileusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryImageinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryImages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryInfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryIwlinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLanglinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinkshere;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPageimages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPageprops;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRedirects;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryStashimageinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTemplates;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTranscludedin;

/** Which properties to get for the queried pages. */
public enum QueryProp {
	CATEGORIES("categories", QueryCategories.class, Site.SET_ALL),
	CATEGORYINFO("categoryinfo", QueryCategoryinfo.class, Site.SET_ALL),
	CIRRUSBUILDDOC("cirrusbuilddoc", QueryCirrusbuilddoc.class, Site.SET_ALL),
	CIRRUSCOMPSUGGESTBUILDDOC(
			"cirruscompsuggestbuilddoc", QueryCirruscompsuggestbuilddoc.class, Site.SET_ALL),
	CIRRUSDOC("cirrusdoc", QueryCirrusdoc.class, Site.SET_ALL),
	CONTRIBUTORS("contributors", QueryContributors.class, Site.SET_ALL),
	DELETEDREVISIONS("deletedrevisions", QueryDeletedrevisions.class, Site.SET_ALL),
	DUPLICATEFILES("duplicatefiles", QueryDuplicatefiles.class, Site.SET_ALL),
	EXTLINKS("extlinks", QueryExtlinks.class, Site.SET_ALL),
	EXTRACTS("extracts", QueryExtracts.class, Site.SET_ALL),
	FILEUSAGE("fileusage", QueryFileusage.class, Site.SET_ALL),
	IMAGEINFO("imageinfo", QueryImageinfo.class, Site.SET_ALL),
	IMAGES("images", QueryImages.class, Site.SET_ALL),
	INFO("info", QueryInfo.class, Site.SET_ALL),
	IWLINKS("iwlinks", QueryIwlinks.class, Site.SET_ALL),
	LANGLINKS("langlinks", QueryLanglinks.class, Site.SET_ALL),
	LINKS("links", QueryLinks.class, Site.SET_ALL),
	LINKSHERE("linkshere", QueryLinkshere.class, Site.SET_ALL),
	PAGEIMAGES("pageimages", QueryPageimages.class, Site.SET_ALL),
	PAGEPROPS("pageprops", QueryPageprops.class, Site.SET_ALL),
	REDIRECTS("redirects", QueryRedirects.class, Site.SET_ALL),
	REVISIONS("revisions", QueryRevisions.class, Site.SET_ALL),
	STASHIMAGEINFO("stashimageinfo", QueryStashimageinfo.class, Site.SET_ALL),
	TEMPLATES("templates", QueryTemplates.class, Site.SET_ALL),
	TRANSCLUDEDIN("transcludedin", QueryTranscludedin.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryPropModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static sealed interface QueryPropModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE>
			permits QueryCategories,
					QueryCategoryinfo,
					QueryCirrusbuilddoc,
					QueryCirruscompsuggestbuilddoc,
					QueryCirrusdoc,
					QueryContributors,
					QueryDeletedrevisions,
					QueryDuplicatefiles,
					QueryExtlinks,
					QueryExtracts,
					QueryFileusage,
					QueryImageinfo,
					QueryImages,
					QueryInfo,
					QueryIwlinks,
					QueryLanglinks,
					QueryLinks,
					QueryLinkshere,
					QueryPageimages,
					QueryPageprops,
					QueryRedirects,
					QueryRevisions,
					QueryStashimageinfo,
					QueryTemplates,
					QueryTranscludedin {}

	public static class QueryPropSubmodule extends Submodule<QueryProp, QueryPropModule<?>> {
		public QueryPropSubmodule(QueryProp k, QueryPropModule<?> v) {
			super(k, v);
		}
	}

	public static QueryPropSubmodule createSubmodule(QueryPropModule<?> module) {
		return new QueryPropSubmodule(
				switch (module) {
					case QueryCategories g -> CATEGORIES;
					case QueryCategoryinfo g -> CATEGORYINFO;
					case QueryCirrusbuilddoc g -> CIRRUSBUILDDOC;
					case QueryCirruscompsuggestbuilddoc g -> CIRRUSCOMPSUGGESTBUILDDOC;
					case QueryCirrusdoc g -> CIRRUSDOC;
					case QueryContributors g -> CONTRIBUTORS;
					case QueryDeletedrevisions g -> DELETEDREVISIONS;
					case QueryDuplicatefiles g -> DUPLICATEFILES;
					case QueryExtlinks g -> EXTLINKS;
					case QueryExtracts g -> EXTRACTS;
					case QueryFileusage g -> FILEUSAGE;
					case QueryImageinfo g -> IMAGEINFO;
					case QueryImages g -> IMAGES;
					case QueryInfo g -> INFO;
					case QueryIwlinks g -> IWLINKS;
					case QueryLanglinks g -> LANGLINKS;
					case QueryLinks g -> LINKS;
					case QueryLinkshere g -> LINKSHERE;
					case QueryPageimages g -> PAGEIMAGES;
					case QueryPageprops g -> PAGEPROPS;
					case QueryRedirects g -> REDIRECTS;
					case QueryRevisions g -> REVISIONS;
					case QueryStashimageinfo g -> STASHIMAGEINFO;
					case QueryTemplates g -> TEMPLATES;
					case QueryTranscludedin g -> TRANSCLUDEDIN;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryPropSubmodule> createSubmodule(QueryPropModule<?>... modules) {
		var result = new ArrayList<QueryPropSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryProp> set = EnumSet.noneOf(QueryProp.class);

		public QueryProp[] build() {
			return set.toArray(QueryProp[]::new);
		}

		public Builder CATEGORIES() {
			set.add(CATEGORIES);
			return this;
		}

		public Builder CATEGORYINFO() {
			set.add(CATEGORYINFO);
			return this;
		}

		public Builder CIRRUSBUILDDOC() {
			set.add(CIRRUSBUILDDOC);
			return this;
		}

		public Builder CIRRUSCOMPSUGGESTBUILDDOC() {
			set.add(CIRRUSCOMPSUGGESTBUILDDOC);
			return this;
		}

		public Builder CIRRUSDOC() {
			set.add(CIRRUSDOC);
			return this;
		}

		public Builder CONTRIBUTORS() {
			set.add(CONTRIBUTORS);
			return this;
		}

		public Builder DELETEDREVISIONS() {
			set.add(DELETEDREVISIONS);
			return this;
		}

		public Builder DUPLICATEFILES() {
			set.add(DUPLICATEFILES);
			return this;
		}

		public Builder EXTLINKS() {
			set.add(EXTLINKS);
			return this;
		}

		public Builder EXTRACTS() {
			set.add(EXTRACTS);
			return this;
		}

		public Builder FILEUSAGE() {
			set.add(FILEUSAGE);
			return this;
		}

		public Builder IMAGEINFO() {
			set.add(IMAGEINFO);
			return this;
		}

		public Builder IMAGES() {
			set.add(IMAGES);
			return this;
		}

		public Builder INFO() {
			set.add(INFO);
			return this;
		}

		public Builder IWLINKS() {
			set.add(IWLINKS);
			return this;
		}

		public Builder LANGLINKS() {
			set.add(LANGLINKS);
			return this;
		}

		public Builder LINKS() {
			set.add(LINKS);
			return this;
		}

		public Builder LINKSHERE() {
			set.add(LINKSHERE);
			return this;
		}

		public Builder PAGEIMAGES() {
			set.add(PAGEIMAGES);
			return this;
		}

		public Builder PAGEPROPS() {
			set.add(PAGEPROPS);
			return this;
		}

		public Builder REDIRECTS() {
			set.add(REDIRECTS);
			return this;
		}

		public Builder REVISIONS() {
			set.add(REVISIONS);
			return this;
		}

		public Builder STASHIMAGEINFO() {
			set.add(STASHIMAGEINFO);
			return this;
		}

		public Builder TEMPLATES() {
			set.add(TEMPLATES);
			return this;
		}

		public Builder TRANSCLUDEDIN() {
			set.add(TRANSCLUDEDIN);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public Class<? extends QueryPropModule<?>> getType() {
		return this.type;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryProp(
			String jsonValue,
			Class<? extends QueryPropModule<?>> type,
			java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.type = type;
		this.supportedSites = supportedSites;
	}
}
