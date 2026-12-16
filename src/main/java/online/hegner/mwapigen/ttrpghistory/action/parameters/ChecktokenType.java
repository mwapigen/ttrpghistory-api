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

/** Type of token being tested. */
@Getter
@RequiredArgsConstructor
public enum ChecktokenType {
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CSRF("csrf", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
