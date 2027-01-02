package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryFileusageProp {
	PAGEID("pageid", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryFileusageProp> set = EnumSet.noneOf(QueryFileusageProp.class);

		public QueryFileusageProp[] build() {
			return set.toArray(QueryFileusageProp[]::new);
		}

		public Builder PAGEID() {
			set.add(PAGEID);
			return this;
		}

		public Builder REDIRECT() {
			set.add(REDIRECT);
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

	private QueryFileusageProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
