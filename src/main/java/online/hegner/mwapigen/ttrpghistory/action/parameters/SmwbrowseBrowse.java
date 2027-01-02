package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Specifies the type of browse activity */
public enum SmwbrowseBrowse {
	CATEGORY("category", Site.SET_ALL),
	CONCEPT("concept", Site.SET_ALL),
	PAGE("page", Site.SET_ALL),
	PROPERTY("property", Site.SET_ALL),
	PSUBJECT("psubject", Site.SET_ALL),
	PVALUE("pvalue", Site.SET_ALL),
	SUBJECT("subject", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private SmwbrowseBrowse(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
