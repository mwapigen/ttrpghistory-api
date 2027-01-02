package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Filter based on whether a page has langlinks. Note that this may not consider langlinks added by
 * extensions.
 */
public enum QueryAllpagesFilterlanglinks {
	ALL("all", Site.SET_ALL),
	WITHLANGLINKS("withlanglinks", Site.SET_ALL),
	WITHOUTLANGLINKS("withoutlanglinks", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllpagesFilterlanglinks(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
