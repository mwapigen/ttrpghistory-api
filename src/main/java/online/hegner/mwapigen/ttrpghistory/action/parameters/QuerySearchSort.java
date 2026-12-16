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

/** Set the sort order of returned results. */
@Getter
@RequiredArgsConstructor
public enum QuerySearchSort {
	CREATE_TIMESTAMP_ASC("create_timestamp_asc", Site.SET_ALL),
	CREATE_TIMESTAMP_DESC("create_timestamp_desc", Site.SET_ALL),
	INCOMING_LINKS_ASC("incoming_links_asc", Site.SET_ALL),
	INCOMING_LINKS_DESC("incoming_links_desc", Site.SET_ALL),
	JUST_MATCH("just_match", Site.SET_ALL),
	LAST_EDIT_ASC("last_edit_asc", Site.SET_ALL),
	LAST_EDIT_DESC("last_edit_desc", Site.SET_ALL),
	NONE("none", Site.SET_ALL),
	RANDOM("random", Site.SET_ALL),
	RELEVANCE("relevance", Site.SET_ALL),
	USER_RANDOM("user_random", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
