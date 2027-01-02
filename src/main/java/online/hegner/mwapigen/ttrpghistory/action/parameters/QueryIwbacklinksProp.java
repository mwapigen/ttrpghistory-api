package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryIwbacklinksProp {
	IWPREFIX("iwprefix", Site.SET_ALL),
	IWTITLE("iwtitle", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryIwbacklinksProp> set = EnumSet.noneOf(QueryIwbacklinksProp.class);

		public QueryIwbacklinksProp[] build() {
			return set.toArray(QueryIwbacklinksProp[]::new);
		}

		public Builder IWPREFIX() {
			set.add(IWPREFIX);
			return this;
		}

		public Builder IWTITLE() {
			set.add(IWTITLE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryIwbacklinksProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
