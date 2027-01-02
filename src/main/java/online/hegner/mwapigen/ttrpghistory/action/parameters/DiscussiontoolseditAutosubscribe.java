package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Automatically subscribe the user to the talk page thread? */
public enum DiscussiontoolseditAutosubscribe {
	DEFAULT("default", Site.SET_ALL),
	NO("no", Site.SET_ALL),
	YES("yes", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private DiscussiontoolseditAutosubscribe(
			String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
