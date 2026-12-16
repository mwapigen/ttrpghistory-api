package online.hegner.mwapigen.ttrpghistory.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/** Format to use for warning and error text output */
@Getter
@RequiredArgsConstructor
public enum MainErrorformat {
	BC("bc", Site.SET_ALL),
	HTML("html", Site.SET_ALL),
	NONE("none", Site.SET_ALL),
	PLAINTEXT("plaintext", Site.SET_ALL),
	RAW("raw", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
