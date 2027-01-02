package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which additional properties to get for each category: */
public enum QueryCategoriesProp {
	HIDDEN("hidden", Site.SET_ALL),
	SORTKEY("sortkey", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategoriesProp> set = EnumSet.noneOf(QueryCategoriesProp.class);

		public QueryCategoriesProp[] build() {
			return set.toArray(QueryCategoriesProp[]::new);
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}

		public Builder SORTKEY() {
			set.add(SORTKEY);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCategoriesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
