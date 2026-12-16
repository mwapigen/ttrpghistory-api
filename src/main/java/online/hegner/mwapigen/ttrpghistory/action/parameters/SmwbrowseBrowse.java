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

/** Specifies the type of browse activity */
@Getter
@RequiredArgsConstructor
public enum SmwbrowseBrowse {
	CATEGORY("category", Site.SET_ALL),
	CONCEPT("concept", Site.SET_ALL),
	PAGE("page", Site.SET_ALL),
	PROPERTY("property", Site.SET_ALL),
	PSUBJECT("psubject", Site.SET_ALL),
	PVALUE("pvalue", Site.SET_ALL),
	SUBJECT("subject", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
