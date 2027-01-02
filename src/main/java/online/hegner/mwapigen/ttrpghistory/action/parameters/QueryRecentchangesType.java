package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which types of changes to show. */
public enum QueryRecentchangesType {
	CATEGORIZE("categorize", Site.SET_ALL),
	EDIT("edit", Site.SET_ALL),
	EXTERNAL("external", Site.SET_ALL),
	LOG("log", Site.SET_ALL),
	NEW("new", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRecentchangesType> set = EnumSet.noneOf(QueryRecentchangesType.class);

		public QueryRecentchangesType[] build() {
			return set.toArray(QueryRecentchangesType[]::new);
		}

		public Builder CATEGORIZE() {
			set.add(CATEGORIZE);
			return this;
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder EXTERNAL() {
			set.add(EXTERNAL);
			return this;
		}

		public Builder LOG() {
			set.add(LOG);
			return this;
		}

		public Builder NEW() {
			set.add(NEW);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryRecentchangesType(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
