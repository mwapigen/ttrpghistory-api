package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryLangbacklinksProp {
	LLLANG("lllang", Site.SET_ALL),
	LLTITLE("lltitle", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLangbacklinksProp> set = EnumSet.noneOf(QueryLangbacklinksProp.class);

		public QueryLangbacklinksProp[] build() {
			return set.toArray(QueryLangbacklinksProp[]::new);
		}

		public Builder LLLANG() {
			set.add(LLLANG);
			return this;
		}

		public Builder LLTITLE() {
			set.add(LLTITLE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryLangbacklinksProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
