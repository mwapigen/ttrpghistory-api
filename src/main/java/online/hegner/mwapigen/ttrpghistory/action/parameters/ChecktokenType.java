package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Type of token being tested. */
public enum ChecktokenType {
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CSRF("csrf", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ChecktokenType(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
