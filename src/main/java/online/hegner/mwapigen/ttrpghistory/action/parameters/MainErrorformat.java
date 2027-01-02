package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Format to use for warning and error text output */
public enum MainErrorformat {
	BC("bc", Site.SET_ALL),
	HTML("html", Site.SET_ALL),
	NONE("none", Site.SET_ALL),
	PLAINTEXT("plaintext", Site.SET_ALL),
	RAW("raw", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private MainErrorformat(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
