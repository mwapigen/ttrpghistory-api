package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Content model of the input text. If omitted, title must be specified, and default will be the
 * model of the specified title. Only valid when used with text.
 */
public enum ParseContentmodel {
	GADGETDEFINITION("GadgetDefinition", Site.SET_ALL),
	GEOJSON("GeoJSON", Site.SET_ALL),
	GEOJSON_ALT("GeoJson", Site.SET_ALL),
	CSS("css", Site.SET_ALL),
	JAVASCRIPT("javascript", Site.SET_ALL),
	JSON("json", Site.SET_ALL),
	JSONDATA("jsondata", Site.SET_ALL),
	SMW_SCHEMA("smw/schema", Site.SET_ALL),
	TEXT("text", Site.SET_ALL),
	UNKNOWN("unknown", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ParseContentmodel(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
