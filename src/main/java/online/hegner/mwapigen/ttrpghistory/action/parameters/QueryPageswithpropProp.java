package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which pieces of information to include: */
public enum QueryPageswithpropProp {
	IDS("ids", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	VALUE("value", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPageswithpropProp> set = EnumSet.noneOf(QueryPageswithpropProp.class);

		public QueryPageswithpropProp[] build() {
			return set.toArray(QueryPageswithpropProp[]::new);
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}

		public Builder VALUE() {
			set.add(VALUE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryPageswithpropProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
