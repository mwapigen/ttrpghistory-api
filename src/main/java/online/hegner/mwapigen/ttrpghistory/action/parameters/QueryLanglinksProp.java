package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which additional properties to get for each interlanguage link: */
public enum QueryLanglinksProp {
	AUTONYM("autonym", Site.SET_ALL),
	LANGNAME("langname", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLanglinksProp> set = EnumSet.noneOf(QueryLanglinksProp.class);

		public QueryLanglinksProp[] build() {
			return set.toArray(QueryLanglinksProp[]::new);
		}

		public Builder AUTONYM() {
			set.add(AUTONYM);
			return this;
		}

		public Builder LANGNAME() {
			set.add(LANGNAME);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryLanglinksProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
