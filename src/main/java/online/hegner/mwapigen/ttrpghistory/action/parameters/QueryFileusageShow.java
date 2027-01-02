package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Show only items that meet these criteria: */
public enum QueryFileusageShow {
	NOT_REDIRECT("!redirect", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryFileusageShow> set = EnumSet.noneOf(QueryFileusageShow.class);

		public QueryFileusageShow[] build() {
			return set.toArray(QueryFileusageShow[]::new);
		}

		public Builder NOT_REDIRECT() {
			set.add(NOT_REDIRECT);
			return this;
		}

		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryFileusageShow(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
