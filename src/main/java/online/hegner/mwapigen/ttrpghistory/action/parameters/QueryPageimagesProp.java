package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which information to return: */
public enum QueryPageimagesProp {
	NAME("name", Site.SET_ALL),
	ORIGINAL("original", Site.SET_ALL),
	THUMBNAIL("thumbnail", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPageimagesProp> set = EnumSet.noneOf(QueryPageimagesProp.class);

		public QueryPageimagesProp[] build() {
			return set.toArray(QueryPageimagesProp[]::new);
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder ORIGINAL() {
			set.add(ORIGINAL);
			return this;
		}

		public Builder THUMBNAIL() {
			set.add(THUMBNAIL);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryPageimagesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
