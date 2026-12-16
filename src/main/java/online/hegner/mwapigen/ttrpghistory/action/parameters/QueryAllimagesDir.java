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

/** The direction in which to list. */
@Getter
@RequiredArgsConstructor
public enum QueryAllimagesDir {
	ASCENDING("ascending", Site.SET_ALL),
	DESCENDING("descending", Site.SET_ALL),
	NEWER("newer", Site.SET_ALL),
	OLDER("older", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
