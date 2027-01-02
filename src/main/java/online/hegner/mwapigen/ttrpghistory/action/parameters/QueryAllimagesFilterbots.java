package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * How to filter files uploaded by bots. Can only be used with aisort=timestamp. Cannot be used
 * together with aiuser.
 */
public enum QueryAllimagesFilterbots {
	ALL("all", Site.SET_ALL),
	BOTS("bots", Site.SET_ALL),
	NOBOTS("nobots", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllimagesFilterbots(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
