package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Only list items that meet these criteria. */
public enum QueryWatchlistrawShow {
	NOT_CHANGED("!changed", Site.SET_ALL),
	CHANGED("changed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWatchlistrawShow> set = EnumSet.noneOf(QueryWatchlistrawShow.class);

		public QueryWatchlistrawShow[] build() {
			return set.toArray(QueryWatchlistrawShow[]::new);
		}

		public Builder NOT_CHANGED() {
			set.add(NOT_CHANGED);
			return this;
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

	private QueryWatchlistrawShow(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
