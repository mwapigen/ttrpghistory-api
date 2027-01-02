package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Timestamp format to use for output, 'ISO_8601' or 'MW'. 'MW' is deprecated here, so all clients
 * should switch to 'ISO_8601'. This parameter will be removed, and 'ISO_8601' will become the only
 * output format.
 */
public enum EchomarkseenTimestampFormat {
	ISO_8601("ISO_8601", Site.SET_ALL),
	MW("MW", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private EchomarkseenTimestampFormat(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
