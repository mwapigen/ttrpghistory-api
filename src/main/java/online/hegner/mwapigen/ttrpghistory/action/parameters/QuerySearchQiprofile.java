package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Query independent profile to use (affects ranking algorithm). */
public enum QuerySearchQiprofile {
	CLASSIC("classic", Site.SET_ALL),
	CLASSIC_NOBOOSTLINKS("classic_noboostlinks", Site.SET_ALL),
	EMPTY("empty", Site.SET_ALL),
	ENGINE_AUTOSELECT("engine_autoselect", Site.SET_ALL),
	POPULAR_INCLINKS("popular_inclinks", Site.SET_ALL),
	POPULAR_INCLINKS_PV("popular_inclinks_pv", Site.SET_ALL),
	WSUM_INCLINKS("wsum_inclinks", Site.SET_ALL),
	WSUM_INCLINKS_PV("wsum_inclinks_pv", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QuerySearchQiprofile(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
