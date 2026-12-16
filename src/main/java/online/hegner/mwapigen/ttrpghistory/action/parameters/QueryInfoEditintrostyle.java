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
 * Some intro messages come with optional wrapper frames. Use <kbd>moreframes</kbd> to include them
 * or <kbd>lessframes</kbd> to omit them.
 */
@Getter
@RequiredArgsConstructor
public enum QueryInfoEditintrostyle {
	LESSFRAMES("lessframes", Site.SET_ALL),
	MOREFRAMES("moreframes", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
