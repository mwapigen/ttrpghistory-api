package online.hegner.mwapigen.ttrpghistory;

import java.util.EnumSet;
import lombok.RequiredArgsConstructor;
import lombok.Getter;

@Getter
@RequiredArgsConstructor
public enum Site {
	PF("https://pathfinderwiki.com/w/api.php", "https://pathfinderwiki.com/w/rest.php"),
	SF("https://starfinderwiki.com/w/api.php", "https://starfinderwiki.com/w/rest.php");
	public static final EnumSet<Site> SET_ALL = EnumSet.allOf(Site.class);
	private final String apiURL;
	private final String restURL;
}
