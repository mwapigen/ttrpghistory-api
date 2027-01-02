package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Filter protections based on cascadingness (ignored when apprtype isn't set). */
public enum QueryAllpagesPrfiltercascade {
	ALL("all", Site.SET_ALL),
	CASCADING("cascading", Site.SET_ALL),
	NONCASCADING("noncascading", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllpagesPrfiltercascade(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
