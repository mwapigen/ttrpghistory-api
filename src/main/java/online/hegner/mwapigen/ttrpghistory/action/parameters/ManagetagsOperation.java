package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Which operation to perform: */
public enum ManagetagsOperation {
	ACTIVATE("activate", Site.SET_ALL),
	CREATE("create", Site.SET_ALL),
	DEACTIVATE("deactivate", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ManagetagsOperation(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
