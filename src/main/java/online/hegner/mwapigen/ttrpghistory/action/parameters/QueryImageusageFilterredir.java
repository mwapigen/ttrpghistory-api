package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * How to filter for redirects. If set to nonredirects when iuredirect is enabled, this is only
 * applied to the second level.
 */
public enum QueryImageusageFilterredir {
	ALL("all", Site.SET_ALL),
	NONREDIRECTS("nonredirects", Site.SET_ALL),
	REDIRECTS("redirects", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryImageusageFilterredir(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
