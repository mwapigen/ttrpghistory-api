package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Detail level for <var>intestactions</var>. Use the [[Special:ApiHelp/main|main module]]'s
 * <var>errorformat</var> and <var>errorlang</var> parameters to control the format of the messages
 * returned.
 */
public enum QueryInfoTestactionsdetail {
	BOOLEAN("boolean", Site.SET_ALL),
	FULL("full", Site.SET_ALL),
	QUICK("quick", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryInfoTestactionsdetail(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
