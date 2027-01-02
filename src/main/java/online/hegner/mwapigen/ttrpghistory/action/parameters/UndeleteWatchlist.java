package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Unconditionally add or remove the page from the current user's watchlist, use preferences
 * (ignored for bot users) or do not change watch.
 */
public enum UndeleteWatchlist {
	NOCHANGE("nochange", Site.SET_ALL),
	PREFERENCES("preferences", Site.SET_ALL),
	UNWATCH("unwatch", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private UndeleteWatchlist(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
