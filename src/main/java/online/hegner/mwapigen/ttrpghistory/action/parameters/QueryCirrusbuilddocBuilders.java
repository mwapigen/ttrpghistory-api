package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Type of data to extract */
public enum QueryCirrusbuilddocBuilders {
	CONTENT("content", Site.SET_ALL),
	LINKS("links", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCirrusbuilddocBuilders> set =
				EnumSet.noneOf(QueryCirrusbuilddocBuilders.class);

		public QueryCirrusbuilddocBuilders[] build() {
			return set.toArray(QueryCirrusbuilddocBuilders[]::new);
		}

		public Builder CONTENT() {
			set.add(CONTENT);
			return this;
		}

		public Builder LINKS() {
			set.add(LINKS);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCirrusbuilddocBuilders(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
