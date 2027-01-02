package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** If specified, notifications will be returned formatted this way. */
public enum QueryNotificationsFormat {
	FLYOUT("flyout", Site.SET_ALL),
	HTML("html", Site.SET_ALL),
	MODEL("model", Site.SET_ALL),
	SPECIAL("special", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryNotificationsFormat(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
