package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Notifier types for which to return notifications. */
public enum QueryNotificationsNotifiertypes {
	EMAIL("email", Site.SET_ALL),
	WEB("web", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsNotifiertypes> set =
				EnumSet.noneOf(QueryNotificationsNotifiertypes.class);

		public QueryNotificationsNotifiertypes[] build() {
			return set.toArray(QueryNotificationsNotifiertypes[]::new);
		}

		public Builder EMAIL() {
			set.add(EMAIL);
			return this;
		}

		public Builder WEB() {
			set.add(WEB);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryNotificationsNotifiertypes(
			String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
