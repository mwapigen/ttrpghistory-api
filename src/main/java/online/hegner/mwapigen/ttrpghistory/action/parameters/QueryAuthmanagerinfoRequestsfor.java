package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Fetch information about the authentication requests needed for the specified authentication
 * action.
 */
public enum QueryAuthmanagerinfoRequestsfor {
	CHANGE("change", Site.SET_ALL),
	CREATE("create", Site.SET_ALL),
	CREATE_CONTINUE("create-continue", Site.SET_ALL),
	LINK("link", Site.SET_ALL),
	LINK_CONTINUE("link-continue", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	LOGIN_CONTINUE("login-continue", Site.SET_ALL),
	REMOVE("remove", Site.SET_ALL),
	UNLINK("unlink", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAuthmanagerinfoRequestsfor(
			String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
