package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryAllcategoriesProp {
	HIDDEN("hidden", Site.SET_ALL),
	SIZE("size", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllcategoriesProp> set = EnumSet.noneOf(QueryAllcategoriesProp.class);

		public QueryAllcategoriesProp[] build() {
			return set.toArray(QueryAllcategoriesProp[]::new);
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllcategoriesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
