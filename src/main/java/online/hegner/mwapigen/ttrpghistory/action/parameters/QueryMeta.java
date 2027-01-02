package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAllmessages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryAuthmanagerinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryFilerepoinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLanguageinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryLinterstats;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryNotifications;
import online.hegner.mwapigen.ttrpghistory.action.modules.QuerySiteinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryTokens;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryUnreadnotificationpages;
import online.hegner.mwapigen.ttrpghistory.action.modules.QueryUserinfo;

/** Which metadata to get. */
public enum QueryMeta {
	ALLMESSAGES("allmessages", QueryAllmessages.class, Site.SET_ALL),
	AUTHMANAGERINFO("authmanagerinfo", QueryAuthmanagerinfo.class, Site.SET_ALL),
	FILEREPOINFO("filerepoinfo", QueryFilerepoinfo.class, Site.SET_ALL),
	LANGUAGEINFO("languageinfo", QueryLanguageinfo.class, Site.SET_ALL),
	LINTERSTATS("linterstats", QueryLinterstats.class, Site.SET_ALL),
	NOTIFICATIONS("notifications", QueryNotifications.class, Site.SET_ALL),
	SITEINFO("siteinfo", QuerySiteinfo.class, Site.SET_ALL),
	TOKENS("tokens", QueryTokens.class, Site.SET_ALL),
	UNREADNOTIFICATIONPAGES(
			"unreadnotificationpages", QueryUnreadnotificationpages.class, Site.SET_ALL),
	USERINFO("userinfo", QueryUserinfo.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends QueryMetaModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static sealed interface QueryMetaModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE>
			permits QueryAllmessages,
					QueryAuthmanagerinfo,
					QueryFilerepoinfo,
					QueryLanguageinfo,
					QueryLinterstats,
					QueryNotifications,
					QuerySiteinfo,
					QueryTokens,
					QueryUnreadnotificationpages,
					QueryUserinfo {}

	public static class QueryMetaSubmodule extends Submodule<QueryMeta, QueryMetaModule<?>> {
		public QueryMetaSubmodule(QueryMeta k, QueryMetaModule<?> v) {
			super(k, v);
		}
	}

	public static QueryMetaSubmodule createSubmodule(QueryMetaModule<?> module) {
		return new QueryMetaSubmodule(
				switch (module) {
					case QueryAllmessages g -> ALLMESSAGES;
					case QueryAuthmanagerinfo g -> AUTHMANAGERINFO;
					case QueryFilerepoinfo g -> FILEREPOINFO;
					case QueryLanguageinfo g -> LANGUAGEINFO;
					case QueryLinterstats g -> LINTERSTATS;
					case QueryNotifications g -> NOTIFICATIONS;
					case QuerySiteinfo g -> SITEINFO;
					case QueryTokens g -> TOKENS;
					case QueryUnreadnotificationpages g -> UNREADNOTIFICATIONPAGES;
					case QueryUserinfo g -> USERINFO;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<QueryMetaSubmodule> createSubmodule(QueryMetaModule<?>... modules) {
		var result = new ArrayList<QueryMetaSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMeta> set = EnumSet.noneOf(QueryMeta.class);

		public QueryMeta[] build() {
			return set.toArray(QueryMeta[]::new);
		}

		public Builder ALLMESSAGES() {
			set.add(ALLMESSAGES);
			return this;
		}

		public Builder AUTHMANAGERINFO() {
			set.add(AUTHMANAGERINFO);
			return this;
		}

		public Builder FILEREPOINFO() {
			set.add(FILEREPOINFO);
			return this;
		}

		public Builder LANGUAGEINFO() {
			set.add(LANGUAGEINFO);
			return this;
		}

		public Builder LINTERSTATS() {
			set.add(LINTERSTATS);
			return this;
		}

		public Builder NOTIFICATIONS() {
			set.add(NOTIFICATIONS);
			return this;
		}

		public Builder SITEINFO() {
			set.add(SITEINFO);
			return this;
		}

		public Builder TOKENS() {
			set.add(TOKENS);
			return this;
		}

		public Builder UNREADNOTIFICATIONPAGES() {
			set.add(UNREADNOTIFICATIONPAGES);
			return this;
		}

		public Builder USERINFO() {
			set.add(USERINFO);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public Class<? extends QueryMetaModule<?>> getType() {
		return this.type;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryMeta(
			String jsonValue,
			Class<? extends QueryMetaModule<?>> type,
			java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.type = type;
		this.supportedSites = supportedSites;
	}
}
