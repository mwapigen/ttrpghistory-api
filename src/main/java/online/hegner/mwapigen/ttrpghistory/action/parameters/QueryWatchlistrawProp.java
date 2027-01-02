package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which additional properties to get: */
public enum QueryWatchlistrawProp {
	CHANGED("changed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWatchlistrawProp> set = EnumSet.noneOf(QueryWatchlistrawProp.class);

		public QueryWatchlistrawProp[] build() {
			return set.toArray(QueryWatchlistrawProp[]::new);
		}

		public Builder CHANGED() {
			set.add(CHANGED);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryWatchlistrawProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
