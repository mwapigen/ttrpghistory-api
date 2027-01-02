package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Return only local or only nonlocal entries of the interwiki map. */
public enum QuerySiteinfoFilteriw {
	NOT_LOCAL("!local", Site.SET_ALL),
	LOCAL("local", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QuerySiteinfoFilteriw(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
