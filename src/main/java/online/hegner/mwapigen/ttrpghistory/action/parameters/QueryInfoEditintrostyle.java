package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Some intro messages come with optional wrapper frames. Use <kbd>moreframes</kbd> to include them
 * or <kbd>lessframes</kbd> to omit them.
 */
public enum QueryInfoEditintrostyle {
	LESSFRAMES("lessframes", Site.SET_ALL),
	MOREFRAMES("moreframes", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryInfoEditintrostyle(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
