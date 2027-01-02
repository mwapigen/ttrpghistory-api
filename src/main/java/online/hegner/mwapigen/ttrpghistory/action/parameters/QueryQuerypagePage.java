package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** The name of the special page. Note, this is case-sensitive. */
public enum QueryQuerypagePage {
	ANCIENTPAGES("Ancientpages", Site.SET_ALL),
	BROKENREDIRECTS("BrokenRedirects", Site.SET_ALL),
	DEADENDPAGES("Deadendpages", Site.SET_ALL),
	DOUBLEREDIRECTS("DoubleRedirects", Site.SET_ALL),
	FEWESTREVISIONS("Fewestrevisions", Site.SET_ALL),
	GADGETUSAGE("GadgetUsage", Site.SET_ALL),
	LISTDUPLICATEDFILES("ListDuplicatedFiles", Site.SET_ALL),
	LISTREDIRECTS("Listredirects", Site.SET_ALL),
	LONELYPAGES("Lonelypages", Site.SET_ALL),
	LONGPAGES("Longpages", Site.SET_ALL),
	MEDIASTATISTICS("MediaStatistics", Site.SET_ALL),
	MOSTCATEGORIES("Mostcategories", Site.SET_ALL),
	MOSTIMAGES("Mostimages", Site.SET_ALL),
	MOSTINTERWIKIS("Mostinterwikis", Site.SET_ALL),
	MOSTLINKED("Mostlinked", Site.SET_ALL),
	MOSTLINKEDCATEGORIES("Mostlinkedcategories", Site.SET_ALL),
	MOSTLINKEDTEMPLATES("Mostlinkedtemplates", Site.SET_ALL),
	MOSTREVISIONS("Mostrevisions", Site.SET_ALL),
	SHORTPAGES("Shortpages", Site.SET_ALL),
	UNCATEGORIZEDCATEGORIES("Uncategorizedcategories", Site.SET_ALL),
	UNCATEGORIZEDIMAGES("Uncategorizedimages", Site.SET_ALL),
	UNCATEGORIZEDPAGES("Uncategorizedpages", Site.SET_ALL),
	UNCATEGORIZEDTEMPLATES("Uncategorizedtemplates", Site.SET_ALL),
	UNUSEDCATEGORIES("Unusedcategories", Site.SET_ALL),
	UNUSEDIMAGES("Unusedimages", Site.SET_ALL),
	UNUSEDTEMPLATES("Unusedtemplates", Site.SET_ALL),
	UNWATCHEDPAGES("Unwatchedpages", Site.SET_ALL),
	WANTEDCATEGORIES("Wantedcategories", Site.SET_ALL),
	WANTEDFILES("Wantedfiles", Site.SET_ALL),
	WANTEDPAGES("Wantedpages", Site.SET_ALL),
	WANTEDTEMPLATES("Wantedtemplates", Site.SET_ALL),
	WITHOUTINTERWIKI("Withoutinterwiki", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryQuerypagePage(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
