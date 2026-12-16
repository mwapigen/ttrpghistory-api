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

@Getter
@RequiredArgsConstructor
public enum DiscussiontoolseditUseskin {
	APIOUTPUT("apioutput", Site.SET_ALL),
	AUTHENTICATION_POPUP("authentication-popup", Site.SET_ALL),
	FALLBACK("fallback", Site.SET_ALL),
	JSON("json", Site.SET_ALL),
	VECTOR("vector", Site.SET_ALL),
	VECTOR_2022("vector-2022", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
