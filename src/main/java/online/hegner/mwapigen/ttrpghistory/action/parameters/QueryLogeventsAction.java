package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/**
 * Filter log actions to only this action. Overrides <var>letype</var>. In the list of possible
 * values, values with the asterisk wildcard such as <kbd>action/*</kbd> can have different strings
 * after the slash (/).
 */
public enum QueryLogeventsAction {
	BLOCK_BLOCK("block/block", Site.SET_ALL),
	BLOCK_REBLOCK("block/reblock", Site.SET_ALL),
	BLOCK_UNBLOCK("block/unblock", Site.SET_ALL),
	CONTENTMODEL_CHANGE("contentmodel/change", Site.SET_ALL),
	CONTENTMODEL_NEW("contentmodel/new", Site.SET_ALL),
	CREATE_CREATE("create/create", Site.SET_ALL),
	DELETE_DELETE("delete/delete", Site.SET_ALL),
	DELETE_DELETE_REDIR("delete/delete_redir", Site.SET_ALL),
	DELETE_DELETE_REDIR2("delete/delete_redir2", Site.SET_ALL),
	DELETE_EVENT("delete/event", Site.SET_ALL),
	DELETE_RESTORE("delete/restore", Site.SET_ALL),
	DELETE_REVISION("delete/revision", Site.SET_ALL),
	IMPORT_INTERWIKI("import/interwiki", Site.SET_ALL),
	IMPORT_UPLOAD("import/upload", Site.SET_ALL),
	INTERWIKI("interwiki/*", Site.SET_ALL),
	MANAGETAGS_ACTIVATE("managetags/activate", Site.SET_ALL),
	MANAGETAGS_CREATE("managetags/create", Site.SET_ALL),
	MANAGETAGS_DEACTIVATE("managetags/deactivate", Site.SET_ALL),
	MANAGETAGS_DELETE("managetags/delete", Site.SET_ALL),
	MERGE_MERGE("merge/merge", Site.SET_ALL),
	MOVE_MOVE("move/move", Site.SET_ALL),
	MOVE_MOVE_REDIR("move/move_redir", Site.SET_ALL),
	MWOAUTHCONSUMER("mwoauthconsumer/*", Site.SET_ALL),
	NEWUSERS_AUTOCREATE("newusers/autocreate", Site.SET_ALL),
	NEWUSERS_BYEMAIL("newusers/byemail", Site.SET_ALL),
	NEWUSERS_CREATE("newusers/create", Site.SET_ALL),
	NEWUSERS_CREATE2("newusers/create2", Site.SET_ALL),
	NEWUSERS_NEWUSERS("newusers/newusers", Site.SET_ALL),
	PATROL_AUTOPATROL("patrol/autopatrol", Site.SET_ALL),
	PATROL_PATROL("patrol/patrol", Site.SET_ALL),
	PROTECT_MODIFY("protect/modify", Site.SET_ALL),
	PROTECT_MOVE_PROT("protect/move_prot", Site.SET_ALL),
	PROTECT_PROTECT("protect/protect", Site.SET_ALL),
	PROTECT_UNPROTECT("protect/unprotect", Site.SET_ALL),
	RENAMEUSER_RENAMEUSER("renameuser/renameuser", Site.SET_ALL),
	RIGHTS_AUTOPROMOTE("rights/autopromote", Site.SET_ALL),
	RIGHTS_RIGHTS("rights/rights", Site.SET_ALL),
	SMW_MAINTENANCE("smw/maintenance", Site.SET_ALL),
	SUPPRESS_BLOCK("suppress/block", Site.SET_ALL),
	SUPPRESS_DELETE("suppress/delete", Site.SET_ALL),
	SUPPRESS_EVENT("suppress/event", Site.SET_ALL),
	SUPPRESS_REBLOCK("suppress/reblock", Site.SET_ALL),
	SUPPRESS_REVISION("suppress/revision", Site.SET_ALL),
	TAG_UPDATE("tag/update", Site.SET_ALL),
	THANKS("thanks/*", Site.SET_ALL),
	UPLOAD_OVERWRITE("upload/overwrite", Site.SET_ALL),
	UPLOAD_REVERT("upload/revert", Site.SET_ALL),
	UPLOAD_UPLOAD("upload/upload", Site.SET_ALL),
	USERMERGE("usermerge/*", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryLogeventsAction(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
