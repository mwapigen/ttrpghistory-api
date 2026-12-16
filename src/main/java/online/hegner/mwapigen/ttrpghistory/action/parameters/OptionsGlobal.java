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

/**
 * What to do if the option was set globally using the GlobalPreferences extension.
 * <kbd>ignore</kbd>: Do nothing. The option remains with its previous value. <kbd>override</kbd>:
 * Add a local override. <kbd>update</kbd>: Update the option globally.
 */
@Getter
@RequiredArgsConstructor
public enum OptionsGlobal {
	IGNORE("ignore", Site.SET_ALL),
	OVERRIDE("override", Site.SET_ALL),
	UPDATE("update", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
