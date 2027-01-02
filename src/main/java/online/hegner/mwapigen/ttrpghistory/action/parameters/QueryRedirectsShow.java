package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Show only items that meet these criteria: */
public enum QueryRedirectsShow {
	NOT_FRAGMENT("!fragment", Site.SET_ALL),
	FRAGMENT("fragment", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRedirectsShow> set = EnumSet.noneOf(QueryRedirectsShow.class);

		public QueryRedirectsShow[] build() {
			return set.toArray(QueryRedirectsShow[]::new);
		}

		public Builder NOT_FRAGMENT() {
			set.add(NOT_FRAGMENT);
			return this;
		}

		public Builder FRAGMENT() {
			set.add(FRAGMENT);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryRedirectsShow(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
