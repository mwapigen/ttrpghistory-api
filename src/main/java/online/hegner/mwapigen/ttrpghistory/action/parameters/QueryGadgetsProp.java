package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** What gadget information to get: */
public enum QueryGadgetsProp {
	DESC("desc", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	METADATA("metadata", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGadgetsProp> set = EnumSet.noneOf(QueryGadgetsProp.class);

		public QueryGadgetsProp[] build() {
			return set.toArray(QueryGadgetsProp[]::new);
		}

		public Builder DESC() {
			set.add(DESC);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder METADATA() {
			set.add(METADATA);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryGadgetsProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
