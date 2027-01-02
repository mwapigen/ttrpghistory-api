package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which kind of categories to show. */
public enum QueryCategoriesShow {
	NOT_HIDDEN("!hidden", Site.SET_ALL),
	HIDDEN("hidden", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategoriesShow> set = EnumSet.noneOf(QueryCategoriesShow.class);

		public QueryCategoriesShow[] build() {
			return set.toArray(QueryCategoriesShow[]::new);
		}

		public Builder NOT_HIDDEN() {
			set.add(NOT_HIDDEN);
			return this;
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCategoriesShow(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
