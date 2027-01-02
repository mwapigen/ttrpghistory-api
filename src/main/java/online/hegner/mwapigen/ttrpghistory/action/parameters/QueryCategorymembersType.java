package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which type of category members to include. Ignored when <kbd>cmsort=timestamp</kbd> is set. */
public enum QueryCategorymembersType {
	FILE("file", Site.SET_ALL),
	PAGE("page", Site.SET_ALL),
	SUBCAT("subcat", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategorymembersType> set =
				EnumSet.noneOf(QueryCategorymembersType.class);

		public QueryCategorymembersType[] build() {
			return set.toArray(QueryCategorymembersType[]::new);
		}

		public Builder FILE() {
			set.add(FILE);
			return this;
		}

		public Builder PAGE() {
			set.add(PAGE);
			return this;
		}

		public Builder SUBCAT() {
			set.add(SUBCAT);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCategorymembersType(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
