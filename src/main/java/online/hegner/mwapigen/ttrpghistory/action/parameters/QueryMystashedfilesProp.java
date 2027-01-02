package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to fetch for the files. */
public enum QueryMystashedfilesProp {
	SIZE("size", Site.SET_ALL),
	TYPE("type", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryMystashedfilesProp> set =
				EnumSet.noneOf(QueryMystashedfilesProp.class);

		public QueryMystashedfilesProp[] build() {
			return set.toArray(QueryMystashedfilesProp[]::new);
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryMystashedfilesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
