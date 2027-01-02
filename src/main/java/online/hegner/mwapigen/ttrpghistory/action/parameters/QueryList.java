package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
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
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllusers;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryBacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryBlocks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryCategorymembers;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryEditcount;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryEmbeddedin;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryExturlusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryFilearchive;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryGadgetcategories;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryGadgets;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryImageusage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryIwbacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLangbacklinks;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinterrors;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLogevents;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryMystashedfiles;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPagepropnames;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPageswithprop;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryPrefixsearch;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryProtectedtitles;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryQuerypage;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRandom;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryRecentchanges;
import online.hegner.mwapigen.ttrpghistory.action.modules.QuerySearch;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTags;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryUsercontribs;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryUsers;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryWatchlist;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryWatchlistraw;

/** Which lists to get. */
public enum QueryList {
	ALLCATEGORIES("allcategories", QueryAllcategories.class, Site.SET_ALL),
	ALLDELETEDREVISIONS("alldeletedrevisions", QueryAlldeletedrevisions.class, Site.SET_ALL),
	ALLFILEUSAGES("allfileusages", QueryAllfileusages.class, Site.SET_ALL),
	ALLIMAGES("allimages", QueryAllimages.class, Site.SET_ALL),
	ALLLINKS("alllinks", QueryAlllinks.class, Site.SET_ALL),
	ALLPAGES("allpages", QueryAllpages.class, Site.SET_ALL),
	ALLREDIRECTS("allredirects", QueryAllredirects.class, Site.SET_ALL),
	ALLREVISIONS("allrevisions", QueryAllrevisions.class, Site.SET_ALL),
	ALLTRANSCLUSIONS("alltransclusions", QueryAlltransclusions.class, Site.SET_ALL),
	ALLUSERS("allusers", QueryAllusers.class, Site.SET_ALL),
	BACKLINKS("backlinks", QueryBacklinks.class, Site.SET_ALL),
	BLOCKS("blocks", QueryBlocks.class, Site.SET_ALL),
	CATEGORYMEMBERS("categorymembers", QueryCategorymembers.class, Site.SET_ALL),
	EDITCOUNT("editcount", QueryEditcount.class, Site.SET_ALL),
	EMBEDDEDIN("embeddedin", QueryEmbeddedin.class, Site.SET_ALL),
	EXTURLUSAGE("exturlusage", QueryExturlusage.class, Site.SET_ALL),
	FILEARCHIVE("filearchive", QueryFilearchive.class, Site.SET_ALL),
	GADGETCATEGORIES("gadgetcategories", QueryGadgetcategories.class, Site.SET_ALL),
	GADGETS("gadgets", QueryGadgets.class, Site.SET_ALL),
	IMAGEUSAGE("imageusage", QueryImageusage.class, Site.SET_ALL),
	IWBACKLINKS("iwbacklinks", QueryIwbacklinks.class, Site.SET_ALL),
	LANGBACKLINKS("langbacklinks", QueryLangbacklinks.class, Site.SET_ALL),
	LINTERRORS("linterrors", QueryLinterrors.class, Site.SET_ALL),
	LOGEVENTS("logevents", QueryLogevents.class, Site.SET_ALL),
	MYSTASHEDFILES("mystashedfiles", QueryMystashedfiles.class, Site.SET_ALL),
	PAGEPROPNAMES("pagepropnames", QueryPagepropnames.class, Site.SET_ALL),
	PAGESWITHPROP("pageswithprop", QueryPageswithprop.class, Site.SET_ALL),
	PREFIXSEARCH("prefixsearch", QueryPrefixsearch.class, Site.SET_ALL),
	PROTECTEDTITLES("protectedtitles", QueryProtectedtitles.class, Site.SET_ALL),
	QUERYPAGE("querypage", QueryQuerypage.class, Site.SET_ALL),
	RANDOM("random", QueryRandom.class, Site.SET_ALL),
	RECENTCHANGES("recentchanges", QueryRecentchanges.class, Site.SET_ALL),
	SEARCH("search", QuerySearch.class, Site.SET_ALL),
	TAGS("tags", QueryTags.class, Site.SET_ALL),
	USERCONTRIBS("usercontribs", QueryUsercontribs.class, Site.SET_ALL),
	USERS("users", QueryUsers.class, Site.SET_ALL),
	WATCHLIST("watchlist", QueryWatchlist.class, Site.SET_ALL),
	WATCHLISTRAW("watchlistraw", QueryWatchlistraw.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryListModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static sealed interface QueryListModule<RESPONSE extends ApiResponse>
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
					QueryAllusers,
					QueryBacklinks,
					QueryBlocks,
					QueryCategorymembers,
					QueryEditcount,
					QueryEmbeddedin,
					QueryExturlusage,
					QueryFilearchive,
					QueryGadgetcategories,
					QueryGadgets,
					QueryImageusage,
					QueryIwbacklinks,
					QueryLangbacklinks,
					QueryLinterrors,
					QueryLogevents,
					QueryMystashedfiles,
					QueryPagepropnames,
					QueryPageswithprop,
					QueryPrefixsearch,
					QueryProtectedtitles,
					QueryQuerypage,
					QueryRandom,
					QueryRecentchanges,
					QuerySearch,
					QueryTags,
					QueryUsercontribs,
					QueryUsers,
					QueryWatchlist,
					QueryWatchlistraw {}

	public static class QueryListSubmodule extends Submodule<QueryList, QueryListModule<?>> {
		public QueryListSubmodule(QueryList k, QueryListModule<?> v) {
			super(k, v);
		}
	}

	public static QueryListSubmodule createSubmodule(QueryListModule<?> module) {
		return new QueryListSubmodule(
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
					case QueryAllusers g -> ALLUSERS;
					case QueryBacklinks g -> BACKLINKS;
					case QueryBlocks g -> BLOCKS;
					case QueryCategorymembers g -> CATEGORYMEMBERS;
					case QueryEditcount g -> EDITCOUNT;
					case QueryEmbeddedin g -> EMBEDDEDIN;
					case QueryExturlusage g -> EXTURLUSAGE;
					case QueryFilearchive g -> FILEARCHIVE;
					case QueryGadgetcategories g -> GADGETCATEGORIES;
					case QueryGadgets g -> GADGETS;
					case QueryImageusage g -> IMAGEUSAGE;
					case QueryIwbacklinks g -> IWBACKLINKS;
					case QueryLangbacklinks g -> LANGBACKLINKS;
					case QueryLinterrors g -> LINTERRORS;
					case QueryLogevents g -> LOGEVENTS;
					case QueryMystashedfiles g -> MYSTASHEDFILES;
					case QueryPagepropnames g -> PAGEPROPNAMES;
					case QueryPageswithprop g -> PAGESWITHPROP;
					case QueryPrefixsearch g -> PREFIXSEARCH;
					case QueryProtectedtitles g -> PROTECTEDTITLES;
					case QueryQuerypage g -> QUERYPAGE;
					case QueryRandom g -> RANDOM;
					case QueryRecentchanges g -> RECENTCHANGES;
					case QuerySearch g -> SEARCH;
					case QueryTags g -> TAGS;
					case QueryUsercontribs g -> USERCONTRIBS;
					case QueryUsers g -> USERS;
					case QueryWatchlist g -> WATCHLIST;
					case QueryWatchlistraw g -> WATCHLISTRAW;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryListSubmodule> createSubmodule(QueryListModule<?>... modules) {
		var result = new ArrayList<QueryListSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryList> set = EnumSet.noneOf(QueryList.class);

		public QueryList[] build() {
			return set.toArray(QueryList[]::new);
		}

		public Builder ALLCATEGORIES() {
			set.add(ALLCATEGORIES);
			return this;
		}

		public Builder ALLDELETEDREVISIONS() {
			set.add(ALLDELETEDREVISIONS);
			return this;
		}

		public Builder ALLFILEUSAGES() {
			set.add(ALLFILEUSAGES);
			return this;
		}

		public Builder ALLIMAGES() {
			set.add(ALLIMAGES);
			return this;
		}

		public Builder ALLLINKS() {
			set.add(ALLLINKS);
			return this;
		}

		public Builder ALLPAGES() {
			set.add(ALLPAGES);
			return this;
		}

		public Builder ALLREDIRECTS() {
			set.add(ALLREDIRECTS);
			return this;
		}

		public Builder ALLREVISIONS() {
			set.add(ALLREVISIONS);
			return this;
		}

		public Builder ALLTRANSCLUSIONS() {
			set.add(ALLTRANSCLUSIONS);
			return this;
		}

		public Builder ALLUSERS() {
			set.add(ALLUSERS);
			return this;
		}

		public Builder BACKLINKS() {
			set.add(BACKLINKS);
			return this;
		}

		public Builder BLOCKS() {
			set.add(BLOCKS);
			return this;
		}

		public Builder CATEGORYMEMBERS() {
			set.add(CATEGORYMEMBERS);
			return this;
		}

		public Builder EDITCOUNT() {
			set.add(EDITCOUNT);
			return this;
		}

		public Builder EMBEDDEDIN() {
			set.add(EMBEDDEDIN);
			return this;
		}

		public Builder EXTURLUSAGE() {
			set.add(EXTURLUSAGE);
			return this;
		}

		public Builder FILEARCHIVE() {
			set.add(FILEARCHIVE);
			return this;
		}

		public Builder GADGETCATEGORIES() {
			set.add(GADGETCATEGORIES);
			return this;
		}

		public Builder GADGETS() {
			set.add(GADGETS);
			return this;
		}

		public Builder IMAGEUSAGE() {
			set.add(IMAGEUSAGE);
			return this;
		}

		public Builder IWBACKLINKS() {
			set.add(IWBACKLINKS);
			return this;
		}

		public Builder LANGBACKLINKS() {
			set.add(LANGBACKLINKS);
			return this;
		}

		public Builder LINTERRORS() {
			set.add(LINTERRORS);
			return this;
		}

		public Builder LOGEVENTS() {
			set.add(LOGEVENTS);
			return this;
		}

		public Builder MYSTASHEDFILES() {
			set.add(MYSTASHEDFILES);
			return this;
		}

		public Builder PAGEPROPNAMES() {
			set.add(PAGEPROPNAMES);
			return this;
		}

		public Builder PAGESWITHPROP() {
			set.add(PAGESWITHPROP);
			return this;
		}

		public Builder PREFIXSEARCH() {
			set.add(PREFIXSEARCH);
			return this;
		}

		public Builder PROTECTEDTITLES() {
			set.add(PROTECTEDTITLES);
			return this;
		}

		public Builder QUERYPAGE() {
			set.add(QUERYPAGE);
			return this;
		}

		public Builder RANDOM() {
			set.add(RANDOM);
			return this;
		}

		public Builder RECENTCHANGES() {
			set.add(RECENTCHANGES);
			return this;
		}

		public Builder SEARCH() {
			set.add(SEARCH);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		public Builder USERCONTRIBS() {
			set.add(USERCONTRIBS);
			return this;
		}

		public Builder USERS() {
			set.add(USERS);
			return this;
		}

		public Builder WATCHLIST() {
			set.add(WATCHLIST);
			return this;
		}

		public Builder WATCHLISTRAW() {
			set.add(WATCHLISTRAW);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public Class<? extends QueryListModule<?>> getType() {
		return this.type;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryList(
			String jsonValue,
			Class<? extends QueryListModule<?>> type,
			java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.type = type;
		this.supportedSites = supportedSites;
	}
}
