package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

public enum QueryAlldeletedrevisionsSlots {
	MAIN("main", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAlldeletedrevisionsSlots> set =
				EnumSet.noneOf(QueryAlldeletedrevisionsSlots.class);

		public QueryAlldeletedrevisionsSlots[] build() {
			return set.toArray(QueryAlldeletedrevisionsSlots[]::new);
		}

		public Builder MAIN() {
			set.add(MAIN);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAlldeletedrevisionsSlots(
			String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
