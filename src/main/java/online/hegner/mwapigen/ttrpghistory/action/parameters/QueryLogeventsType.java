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

/** Filter log entries to only this type. */
@Getter
@RequiredArgsConstructor
public enum QueryLogeventsType {
	EMPTY("", Site.SET_ALL),
	BLOCK("block", Site.SET_ALL),
	CONTENTMODEL("contentmodel", Site.SET_ALL),
	CREATE("create", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL),
	IMPORT("import", Site.SET_ALL),
	INTERWIKI("interwiki", Site.SET_ALL),
	MANAGETAGS("managetags", Site.SET_ALL),
	MERGE("merge", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	MWOAUTHCONSUMER("mwoauthconsumer", Site.SET_ALL),
	NEWUSERS("newusers", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	PROTECT("protect", Site.SET_ALL),
	RENAMEUSER("renameuser", Site.SET_ALL),
	RIGHTS("rights", Site.SET_ALL),
	SMW("smw", Site.SET_ALL),
	SUPPRESS("suppress", Site.SET_ALL),
	TAG("tag", Site.SET_ALL),
	THANKS("thanks", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL),
	USERMERGE("usermerge", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;
}
