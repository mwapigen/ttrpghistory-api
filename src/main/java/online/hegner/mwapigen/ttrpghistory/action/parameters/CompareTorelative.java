package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Use a revision relative to the revision determined from <var>fromtitle</var>, <var>fromid</var>
 * or <var>fromrev</var>. All of the other 'to' options will be ignored.
 */
public enum CompareTorelative {
	CUR("cur", Site.SET_ALL),
	NEXT("next", Site.SET_ALL),
	PREV("prev", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private CompareTorelative(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
