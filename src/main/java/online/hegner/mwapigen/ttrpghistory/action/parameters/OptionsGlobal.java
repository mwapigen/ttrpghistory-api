package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * What to do if the option was set globally using the GlobalPreferences extension.
 * <kbd>ignore</kbd>: Do nothing. The option remains with its previous value. <kbd>override</kbd>:
 * Add a local override. <kbd>update</kbd>: Update the option globally.
 */
public enum OptionsGlobal {
	IGNORE("ignore", Site.SET_ALL),
	OVERRIDE("override", Site.SET_ALL),
	UPDATE("update", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private OptionsGlobal(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
