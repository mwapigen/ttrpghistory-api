package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryTagsProp {
	ACTIVE("active", Site.SET_ALL),
	DEFINED("defined", Site.SET_ALL),
	DESCRIPTION("description", Site.SET_ALL),
	DISPLAYNAME("displayname", Site.SET_ALL),
	HITCOUNT("hitcount", Site.SET_ALL),
	SOURCE("source", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTagsProp> set = EnumSet.noneOf(QueryTagsProp.class);

		public QueryTagsProp[] build() {
			return set.toArray(QueryTagsProp[]::new);
		}

		public Builder ACTIVE() {
			set.add(ACTIVE);
			return this;
		}

		public Builder DEFINED() {
			set.add(DEFINED);
			return this;
		}

		public Builder DESCRIPTION() {
			set.add(DESCRIPTION);
			return this;
		}

		public Builder DISPLAYNAME() {
			set.add(DISPLAYNAME);
			return this;
		}

		public Builder HITCOUNT() {
			set.add(HITCOUNT);
			return this;
		}

		public Builder SOURCE() {
			set.add(SOURCE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryTagsProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
