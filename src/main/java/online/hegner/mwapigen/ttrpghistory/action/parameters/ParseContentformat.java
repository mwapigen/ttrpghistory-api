package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Content serialization format used for the input text. Only valid when used with text. */
public enum ParseContentformat {
	APPLICATION_JSON("application/json", Site.SET_ALL),
	APPLICATION_OCTET_STREAM("application/octet-stream", Site.SET_ALL),
	APPLICATION_UNKNOWN("application/unknown", Site.SET_ALL),
	APPLICATION_X_BINARY("application/x-binary", Site.SET_ALL),
	TEXT_CSS("text/css", Site.SET_ALL),
	TEXT_JAVASCRIPT("text/javascript", Site.SET_ALL),
	TEXT_PLAIN("text/plain", Site.SET_ALL),
	TEXT_UNKNOWN("text/unknown", Site.SET_ALL),
	TEXT_X_WIKI("text/x-wiki", Site.SET_ALL),
	UNKNOWN_UNKNOWN("unknown/unknown", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ParseContentformat(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
