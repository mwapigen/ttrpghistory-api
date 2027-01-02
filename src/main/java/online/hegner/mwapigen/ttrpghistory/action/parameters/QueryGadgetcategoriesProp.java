package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** What gadget category information to get: */
public enum QueryGadgetcategoriesProp {
	MEMBERS("members", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGadgetcategoriesProp> set =
				EnumSet.noneOf(QueryGadgetcategoriesProp.class);

		public QueryGadgetcategoriesProp[] build() {
			return set.toArray(QueryGadgetcategoriesProp[]::new);
		}

		public Builder MEMBERS() {
			set.add(MEMBERS);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryGadgetcategoriesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
