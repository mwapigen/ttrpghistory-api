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

/** Query independent profile to use (affects ranking algorithm). */
@Getter
@RequiredArgsConstructor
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
}
