package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** The notification sections to query (i.e. some combination of 'alert' and 'message'). */
public enum QueryNotificationsSections {
	ALERT("alert", Site.SET_ALL),
	MESSAGE("message", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsSections> set =
				EnumSet.noneOf(QueryNotificationsSections.class);

		public QueryNotificationsSections[] build() {
			return set.toArray(QueryNotificationsSections[]::new);
		}

		public Builder ALERT() {
			set.add(ALERT);
			return this;
		}

		public Builder MESSAGE() {
			set.add(MESSAGE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryNotificationsSections(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
