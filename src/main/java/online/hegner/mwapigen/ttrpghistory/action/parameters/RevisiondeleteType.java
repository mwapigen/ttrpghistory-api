package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Type of revision deletion being performed. */
public enum RevisiondeleteType {
	ARCHIVE("archive", Site.SET_ALL),
	FILEARCHIVE("filearchive", Site.SET_ALL),
	LOGGING("logging", Site.SET_ALL),
	OLDIMAGE("oldimage", Site.SET_ALL),
	REVISION("revision", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private RevisiondeleteType(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
