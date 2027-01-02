package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Apply the selected skin to the parser output. May affect the following properties:
 * <kbd>text</kbd>, <kbd>langlinks</kbd>, <kbd>headitems</kbd>, <kbd>modules</kbd>,
 * <kbd>jsconfigvars</kbd>, <kbd>indicators</kbd>.
 */
public enum ParseUseskin {
	APIOUTPUT("apioutput", Site.SET_ALL),
	AUTHENTICATION_POPUP("authentication-popup", Site.SET_ALL),
	FALLBACK("fallback", Site.SET_ALL),
	JSON("json", Site.SET_ALL),
	VECTOR("vector", Site.SET_ALL),
	VECTOR_2022("vector-2022", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ParseUseskin(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
