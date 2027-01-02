package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import java.util.ArrayList;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllcategories;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAlldeletedrevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllfileusages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllimages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAlllinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllpages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllredirects;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllrevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAlltransclusions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryBacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCategories;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCategorymembers;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryDeletedrevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryDuplicatefiles;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryEmbeddedin;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryExturlusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryFileusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryImages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryImageusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryIwbacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLangbacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinkshere;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPageswithprop;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPrefixsearch;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryProtectedtitles;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryQuerypage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRandom;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRecentchanges;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRedirects;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRevisions;
import online.hegner.mwapigen.ttrpghistory.action.modules.QuerySearch;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTemplates;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTranscludedin;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryWatchlistraw;

public enum SetnotificationtimestampGenerator {
	ALLCATEGORIES("allcategories", QueryAllcategories.class, Site.SET_ALL),
	ALLDELETEDREVISIONS("alldeletedrevisions", QueryAlldeletedrevisions.class, Site.SET_ALL),
	ALLFILEUSAGES("allfileusages", QueryAllfileusages.class, Site.SET_ALL),
	ALLIMAGES("allimages", QueryAllimages.class, Site.SET_ALL),
	ALLLINKS("alllinks", QueryAlllinks.class, Site.SET_ALL),
	ALLPAGES("allpages", QueryAllpages.class, Site.SET_ALL),
	ALLREDIRECTS("allredirects", QueryAllredirects.class, Site.SET_ALL),
	ALLREVISIONS("allrevisions", QueryAllrevisions.class, Site.SET_ALL),
	ALLTRANSCLUSIONS("alltransclusions", QueryAlltransclusions.class, Site.SET_ALL),
	BACKLINKS("backlinks", QueryBacklinks.class, Site.SET_ALL),
	CATEGORIES("categories", QueryCategories.class, Site.SET_ALL),
	CATEGORYMEMBERS("categorymembers", QueryCategorymembers.class, Site.SET_ALL),
	DELETEDREVISIONS("deletedrevisions", QueryDeletedrevisions.class, Site.SET_ALL),
	DUPLICATEFILES("duplicatefiles", QueryDuplicatefiles.class, Site.SET_ALL),
	EMBEDDEDIN("embeddedin", QueryEmbeddedin.class, Site.SET_ALL),
	EXTURLUSAGE("exturlusage", QueryExturlusage.class, Site.SET_ALL),
	FILEUSAGE("fileusage", QueryFileusage.class, Site.SET_ALL),
	IMAGES("images", QueryImages.class, Site.SET_ALL),
	IMAGEUSAGE("imageusage", QueryImageusage.class, Site.SET_ALL),
	IWBACKLINKS("iwbacklinks", QueryIwbacklinks.class, Site.SET_ALL),
	LANGBACKLINKS("langbacklinks", QueryLangbacklinks.class, Site.SET_ALL),
	LINKS("links", QueryLinks.class, Site.SET_ALL),
	LINKSHERE("linkshere", QueryLinkshere.class, Site.SET_ALL),
	PAGESWITHPROP("pageswithprop", QueryPageswithprop.class, Site.SET_ALL),
	PREFIXSEARCH("prefixsearch", QueryPrefixsearch.class, Site.SET_ALL),
	PROTECTEDTITLES("protectedtitles", QueryProtectedtitles.class, Site.SET_ALL),
	QUERYPAGE("querypage", QueryQuerypage.class, Site.SET_ALL),
	RANDOM("random", QueryRandom.class, Site.SET_ALL),
	RECENTCHANGES("recentchanges", QueryRecentchanges.class, Site.SET_ALL),
	REDIRECTS("redirects", QueryRedirects.class, Site.SET_ALL),
	REVISIONS("revisions", QueryRevisions.class, Site.SET_ALL),
	SEARCH("search", QuerySearch.class, Site.SET_ALL),
	TEMPLATES("templates", QueryTemplates.class, Site.SET_ALL),
	TRANSCLUDEDIN("transcludedin", QueryTranscludedin.class, Site.SET_ALL),
	WATCHLIST("watchlist", QueryWatchlist.class, Site.SET_ALL),
	WATCHLISTRAW("watchlistraw", QueryWatchlistraw.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends SetnotificationtimestampGeneratorModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static sealed interface SetnotificationtimestampGeneratorModule<
					RESPONSE extends ApiResponse>
			extends Module<RESPONSE>
			permits QueryAllcategories,
					QueryAlldeletedrevisions,
					QueryAllfileusages,
					QueryAllimages,
					QueryAlllinks,
					QueryAllpages,
					QueryAllredirects,
					QueryAllrevisions,
					QueryAlltransclusions,
					QueryBacklinks,
					QueryCategories,
					QueryCategorymembers,
					QueryDeletedrevisions,
					QueryDuplicatefiles,
					QueryEmbeddedin,
					QueryExturlusage,
					QueryFileusage,
					QueryImages,
					QueryImageusage,
					QueryIwbacklinks,
					QueryLangbacklinks,
					QueryLinks,
					QueryLinkshere,
					QueryPageswithprop,
					QueryPrefixsearch,
					QueryProtectedtitles,
					QueryQuerypage,
					QueryRandom,
					QueryRecentchanges,
					QueryRedirects,
					QueryRevisions,
					QuerySearch,
					QueryTemplates,
					QueryTranscludedin,
					QueryWatchlist,
					QueryWatchlistraw {}

	public static class SetnotificationtimestampGeneratorSubmodule
			extends Submodule<
					SetnotificationtimestampGenerator, SetnotificationtimestampGeneratorModule<?>> {
		public SetnotificationtimestampGeneratorSubmodule(
				SetnotificationtimestampGenerator k, SetnotificationtimestampGeneratorModule<?> v) {
			super(k, v);
		}
	}

	public static SetnotificationtimestampGeneratorSubmodule createSubmodule(
			SetnotificationtimestampGeneratorModule<?> module) {
		return new SetnotificationtimestampGeneratorSubmodule(
				switch (module) {
					case QueryAllcategories g -> ALLCATEGORIES;
					case QueryAlldeletedrevisions g -> ALLDELETEDREVISIONS;
					case QueryAllfileusages g -> ALLFILEUSAGES;
					case QueryAllimages g -> ALLIMAGES;
					case QueryAlllinks g -> ALLLINKS;
					case QueryAllpages g -> ALLPAGES;
					case QueryAllredirects g -> ALLREDIRECTS;
					case QueryAllrevisions g -> ALLREVISIONS;
					case QueryAlltransclusions g -> ALLTRANSCLUSIONS;
					case QueryBacklinks g -> BACKLINKS;
					case QueryCategories g -> CATEGORIES;
					case QueryCategorymembers g -> CATEGORYMEMBERS;
					case QueryDeletedrevisions g -> DELETEDREVISIONS;
					case QueryDuplicatefiles g -> DUPLICATEFILES;
					case QueryEmbeddedin g -> EMBEDDEDIN;
					case QueryExturlusage g -> EXTURLUSAGE;
					case QueryFileusage g -> FILEUSAGE;
					case QueryImages g -> IMAGES;
					case QueryImageusage g -> IMAGEUSAGE;
					case QueryIwbacklinks g -> IWBACKLINKS;
					case QueryLangbacklinks g -> LANGBACKLINKS;
					case QueryLinks g -> LINKS;
					case QueryLinkshere g -> LINKSHERE;
					case QueryPageswithprop g -> PAGESWITHPROP;
					case QueryPrefixsearch g -> PREFIXSEARCH;
					case QueryProtectedtitles g -> PROTECTEDTITLES;
					case QueryQuerypage g -> QUERYPAGE;
					case QueryRandom g -> RANDOM;
					case QueryRecentchanges g -> RECENTCHANGES;
					case QueryRedirects g -> REDIRECTS;
					case QueryRevisions g -> REVISIONS;
					case QuerySearch g -> SEARCH;
					case QueryTemplates g -> TEMPLATES;
					case QueryTranscludedin g -> TRANSCLUDEDIN;
					case QueryWatchlist g -> WATCHLIST;
					case QueryWatchlistraw g -> WATCHLISTRAW;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<SetnotificationtimestampGeneratorSubmodule> createSubmodule(
			SetnotificationtimestampGeneratorModule<?>... modules) {
		var result = new ArrayList<SetnotificationtimestampGeneratorSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public Class<? extends SetnotificationtimestampGeneratorModule<?>> getType() {
		return this.type;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private SetnotificationtimestampGenerator(
			String jsonValue,
			Class<? extends SetnotificationtimestampGeneratorModule<?>> type,
			java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.type = type;
		this.supportedSites = supportedSites;
	}
}
