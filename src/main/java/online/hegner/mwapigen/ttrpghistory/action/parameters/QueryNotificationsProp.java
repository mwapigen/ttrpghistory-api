package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Details to request. */
public enum QueryNotificationsProp {
	COUNT("count", Site.SET_ALL),
	LIST("list", Site.SET_ALL),
	SEENTIME("seenTime", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsProp> set = EnumSet.noneOf(QueryNotificationsProp.class);

		public QueryNotificationsProp[] build() {
			return set.toArray(QueryNotificationsProp[]::new);
		}

		public Builder COUNT() {
			set.add(COUNT);
			return this;
		}

		public Builder LIST() {
			set.add(LIST);
			return this;
		}

		public Builder SEENTIME() {
			set.add(SEENTIME);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryNotificationsProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
