package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** In which direction to sort. */
public enum QueryCategorymembersDir {
	ASC("asc", Site.SET_ALL),
	ASCENDING("ascending", Site.SET_ALL),
	DESC("desc", Site.SET_ALL),
	DESCENDING("descending", Site.SET_ALL),
	NEWER("newer", Site.SET_ALL),
	OLDER("older", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCategorymembersDir(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
