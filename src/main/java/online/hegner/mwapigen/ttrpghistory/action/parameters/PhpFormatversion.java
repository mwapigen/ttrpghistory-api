package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Output formatting */
public enum PhpFormatversion {
	V_1("1", Site.SET_ALL),
	V_2("2", Site.SET_ALL),
	LATEST("latest", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private PhpFormatversion(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
