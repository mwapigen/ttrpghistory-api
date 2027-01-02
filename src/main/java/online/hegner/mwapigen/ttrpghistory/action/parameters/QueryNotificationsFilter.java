package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Filter notifications returned. */
public enum QueryNotificationsFilter {
	NOT_READ("!read", Site.SET_ALL),
	READ("read", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsFilter> set =
				EnumSet.noneOf(QueryNotificationsFilter.class);

		public QueryNotificationsFilter[] build() {
			return set.toArray(QueryNotificationsFilter[]::new);
		}

		public Builder NOT_READ() {
			set.add(NOT_READ);
			return this;
		}

		public Builder READ() {
			set.add(READ);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryNotificationsFilter(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
