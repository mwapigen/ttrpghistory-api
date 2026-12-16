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

/** If specified, notifications will be returned formatted this way. */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsFormat {
	FLYOUT("flyout", Site.SET_ALL),
	HTML("html", Site.SET_ALL),
	MODEL("model", Site.SET_ALL),
	SPECIAL("special", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
