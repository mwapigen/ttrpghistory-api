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
 * Only include users with the given rights. Does not include rights granted by implicit or
 * auto-promoted groups like *, user, or autoconfirmed.
 */
@Getter
@RequiredArgsConstructor
public enum QueryAllusersRights {
	APIHIGHLIMITS("apihighlimits", Site.SET_ALL),
	APPLYCHANGETAGS("applychangetags", Site.SET_ALL),
	AUTOCONFIRMED("autoconfirmed", Site.SET_ALL),
	AUTOCREATEACCOUNT("autocreateaccount", Site.SET_ALL),
	AUTOPATROL("autopatrol", Site.SET_ALL),
	BADCAPTCHA("badcaptcha", Site.SET_ALL),
	BIGDELETE("bigdelete", Site.SET_ALL),
	BLOCK("block", Site.SET_ALL),
	BLOCKEMAIL("blockemail", Site.SET_ALL),
	BOT("bot", Site.SET_ALL),
	BROWSEARCHIVE("browsearchive", Site.SET_ALL),
	CHANGEEMAIL("changeemail", Site.SET_ALL),
	CHANGETAGS("changetags", Site.SET_ALL),
	CONFIRMACCOUNT("confirmaccount", Site.SET_ALL),
	CONFIRMACCOUNT_NOTIFY("confirmaccount-notify", Site.SET_ALL),
	CONFIRMEMAIL("confirmemail", Site.SET_ALL),
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CREATECLASS("createclass", Site.SET_ALL),
	CREATEPAGE("createpage", Site.SET_ALL),
	CREATETALK("createtalk", Site.SET_ALL),
	DELETE("delete", Site.SET_ALL),
	DELETE_REDIRECT("delete-redirect", Site.SET_ALL),
	DELETEBATCH("deletebatch", Site.SET_ALL),
	DELETEBATCH_SPOOF("deletebatch-spoof", Site.SET_ALL),
	DELETECHANGETAGS("deletechangetags", Site.SET_ALL),
	DELETEDHISTORY("deletedhistory", Site.SET_ALL),
	DELETEDTEXT("deletedtext", Site.SET_ALL),
	DELETELOGENTRY("deletelogentry", Site.SET_ALL),
	DELETEREVISION("deleterevision", Site.SET_ALL),
	ECHO_CREATE("echo-create", Site.SET_ALL),
	ECHO_READ_NOTIFICATIONS("echo-read-notifications", Site.SET_ALL),
	EDIT("edit", Site.SET_ALL),
	EDITCONTENTMODEL("editcontentmodel", Site.SET_ALL),
	EDITINTERFACE("editinterface", Site.SET_ALL),
	EDITMYOPTIONS("editmyoptions", Site.SET_ALL),
	EDITMYPRIVATEINFO("editmyprivateinfo", Site.SET_ALL),
	EDITMYUSERCSS("editmyusercss", Site.SET_ALL),
	EDITMYUSERJS("editmyuserjs", Site.SET_ALL),
	EDITMYUSERJSON("editmyuserjson", Site.SET_ALL),
	EDITMYUSERJSREDIRECT("editmyuserjsredirect", Site.SET_ALL),
	EDITMYWATCHLIST("editmywatchlist", Site.SET_ALL),
	EDITPROTECTED("editprotected", Site.SET_ALL),
	EDITRESTRICTEDFIELDS("editrestrictedfields", Site.SET_ALL),
	EDITSEMIPROTECTED("editsemiprotected", Site.SET_ALL),
	EDITSITECSS("editsitecss", Site.SET_ALL),
	EDITSITEJS("editsitejs", Site.SET_ALL),
	EDITSITEJSON("editsitejson", Site.SET_ALL),
	EDITUSERCSS("editusercss", Site.SET_ALL),
	EDITUSERJS("edituserjs", Site.SET_ALL),
	EDITUSERJSON("edituserjson", Site.SET_ALL),
	EDITWIDGETS("editwidgets", Site.SET_ALL),
	EMBEDVIDEO_REFRESHMETADATA("embedvideo-refreshmetadata", Site.SET_ALL),
	HIDEUSER("hideuser", Site.SET_ALL),
	IMPORT("import", Site.SET_ALL),
	IMPORTUPLOAD("importupload", Site.SET_ALL),
	INTERWIKI("interwiki", Site.SET_ALL),
	IPBLOCK_EXEMPT("ipblock-exempt", Site.SET_ALL),
	LINKPURGE("linkpurge", Site.SET_ALL),
	LOGENTRYIMPORT("logentryimport", Site.SET_ALL),
	LOOKUPCREDENTIALS("lookupcredentials", Site.SET_ALL),
	LOOKUPUSERBYEMAIL("lookupuserbyemail", Site.SET_ALL),
	MAILPASSWORD("mailpassword", Site.SET_ALL),
	MANAGE_ALL_PUSH_SUBSCRIPTIONS("manage-all-push-subscriptions", Site.SET_ALL),
	MANAGECHANGETAGS("managechangetags", Site.SET_ALL),
	MARKBOTEDITS("markbotedits", Site.SET_ALL),
	MERGEHISTORY("mergehistory", Site.SET_ALL),
	MINOREDIT("minoredit", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	MOVE_CATEGORYPAGES("move-categorypages", Site.SET_ALL),
	MOVE_ROOTUSERPAGES("move-rootuserpages", Site.SET_ALL),
	MOVE_SUBPAGES("move-subpages", Site.SET_ALL),
	MOVEFILE("movefile", Site.SET_ALL),
	MULTIPAGEEDIT("multipageedit", Site.SET_ALL),
	MWOAUTHMANAGECONSUMER("mwoauthmanageconsumer", Site.SET_ALL),
	MWOAUTHMANAGEMYGRANTS("mwoauthmanagemygrants", Site.SET_ALL),
	MWOAUTHPROPOSECONSUMER("mwoauthproposeconsumer", Site.SET_ALL),
	MWOAUTHSUPPRESS("mwoauthsuppress", Site.SET_ALL),
	MWOAUTHUPDATEOWNCONSUMER("mwoauthupdateownconsumer", Site.SET_ALL),
	MWOAUTHVIEWPRIVATE("mwoauthviewprivate", Site.SET_ALL),
	MWOAUTHVIEWSUPPRESSED("mwoauthviewsuppressed", Site.SET_ALL),
	NOMINORNEWTALK("nominornewtalk", Site.SET_ALL),
	NORATELIMIT("noratelimit", Site.SET_ALL),
	NUKE("nuke", Site.SET_ALL),
	OVERRIDE_EXPORT_DEPTH("override-export-depth", Site.SET_ALL),
	PAGELANG("pagelang", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	PATROLMARKS("patrolmarks", Site.SET_ALL),
	PROTECT("protect", Site.SET_ALL),
	PURGE("purge", Site.SET_ALL),
	READ("read", Site.SET_ALL),
	RENAMEUSER("renameuser", Site.SET_ALL),
	RENDERFILE("renderfile", Site.SET_ALL),
	RENDERFILE_NONSTANDARD("renderfile-nonstandard", Site.SET_ALL),
	REQUESTIPS("requestips", Site.SET_ALL),
	REUPLOAD("reupload", Site.SET_ALL),
	REUPLOAD_OWN("reupload-own", Site.SET_ALL),
	REUPLOAD_SHARED("reupload-shared", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	SENDEMAIL("sendemail", Site.SET_ALL),
	SITEADMIN("siteadmin", Site.SET_ALL),
	SKIPCAPTCHA("skipcaptcha", Site.SET_ALL),
	SMW_ADMIN("smw-admin", Site.SET_ALL),
	SMW_PAGEEDIT("smw-pageedit", Site.SET_ALL),
	SMW_PATTERNEDIT("smw-patternedit", Site.SET_ALL),
	SMW_SCHEMAEDIT("smw-schemaedit", Site.SET_ALL),
	SMW_VIEWEDITPAGEINFO("smw-vieweditpageinfo", Site.SET_ALL),
	SMW_VIEWENTITYASSOCIATEDREVISIONMISMATCH(
			"smw-viewentityassociatedrevisionmismatch", Site.SET_ALL),
	SMW_VIEWJOBQUEUEWATCHLIST("smw-viewjobqueuewatchlist", Site.SET_ALL),
	STASHBASEHTML("stashbasehtml", Site.SET_ALL),
	STASHEDIT("stashedit", Site.SET_ALL),
	SUPPRESSIONLOG("suppressionlog", Site.SET_ALL),
	SUPPRESSREDIRECT("suppressredirect", Site.SET_ALL),
	SUPPRESSREVISION("suppressrevision", Site.SET_ALL),
	THANKS_NOTIFICATION("thanks-notification", Site.SET_ALL),
	UNBLOCKSELF("unblockself", Site.SET_ALL),
	UNDELETE("undelete", Site.SET_ALL),
	UNWATCHEDPAGES("unwatchedpages", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL),
	UPLOAD_BY_URL("upload_by_url", Site.SET_ALL),
	USERMERGE("usermerge", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	USERRIGHTS_INTERWIKI("userrights-interwiki", Site.SET_ALL),
	VIEWEDITTAB("viewedittab", Site.SET_ALL),
	VIEWMYPRIVATEINFO("viewmyprivateinfo", Site.SET_ALL),
	VIEWMYWATCHLIST("viewmywatchlist", Site.SET_ALL),
	VIEWSUPPRESSED("viewsuppressed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllusersRights> set = EnumSet.noneOf(QueryAllusersRights.class);

		public QueryAllusersRights[] build() {
			return set.toArray(QueryAllusersRights[]::new);
		}

		public Builder APIHIGHLIMITS() {
			set.add(APIHIGHLIMITS);
			return this;
		}

		public Builder APPLYCHANGETAGS() {
			set.add(APPLYCHANGETAGS);
			return this;
		}

		public Builder AUTOCONFIRMED() {
			set.add(AUTOCONFIRMED);
			return this;
		}

		public Builder AUTOCREATEACCOUNT() {
			set.add(AUTOCREATEACCOUNT);
			return this;
		}

		public Builder AUTOPATROL() {
			set.add(AUTOPATROL);
			return this;
		}

		public Builder BADCAPTCHA() {
			set.add(BADCAPTCHA);
			return this;
		}

		public Builder BIGDELETE() {
			set.add(BIGDELETE);
			return this;
		}

		public Builder BLOCK() {
			set.add(BLOCK);
			return this;
		}

		public Builder BLOCKEMAIL() {
			set.add(BLOCKEMAIL);
			return this;
		}

		public Builder BOT() {
			set.add(BOT);
			return this;
		}

		public Builder BROWSEARCHIVE() {
			set.add(BROWSEARCHIVE);
			return this;
		}

		public Builder CHANGEEMAIL() {
			set.add(CHANGEEMAIL);
			return this;
		}

		public Builder CHANGETAGS() {
			set.add(CHANGETAGS);
			return this;
		}

		public Builder CONFIRMACCOUNT() {
			set.add(CONFIRMACCOUNT);
			return this;
		}

		public Builder CONFIRMACCOUNT_NOTIFY() {
			set.add(CONFIRMACCOUNT_NOTIFY);
			return this;
		}

		public Builder CONFIRMEMAIL() {
			set.add(CONFIRMEMAIL);
			return this;
		}

		public Builder CREATEACCOUNT() {
			set.add(CREATEACCOUNT);
			return this;
		}

		public Builder CREATECLASS() {
			set.add(CREATECLASS);
			return this;
		}

		public Builder CREATEPAGE() {
			set.add(CREATEPAGE);
			return this;
		}

		public Builder CREATETALK() {
			set.add(CREATETALK);
			return this;
		}

		public Builder DELETE() {
			set.add(DELETE);
			return this;
		}

		public Builder DELETE_REDIRECT() {
			set.add(DELETE_REDIRECT);
			return this;
		}

		public Builder DELETEBATCH() {
			set.add(DELETEBATCH);
			return this;
		}

		public Builder DELETEBATCH_SPOOF() {
			set.add(DELETEBATCH_SPOOF);
			return this;
		}

		public Builder DELETECHANGETAGS() {
			set.add(DELETECHANGETAGS);
			return this;
		}

		public Builder DELETEDHISTORY() {
			set.add(DELETEDHISTORY);
			return this;
		}

		public Builder DELETEDTEXT() {
			set.add(DELETEDTEXT);
			return this;
		}

		public Builder DELETELOGENTRY() {
			set.add(DELETELOGENTRY);
			return this;
		}

		public Builder DELETEREVISION() {
			set.add(DELETEREVISION);
			return this;
		}

		public Builder ECHO_CREATE() {
			set.add(ECHO_CREATE);
			return this;
		}

		public Builder ECHO_READ_NOTIFICATIONS() {
			set.add(ECHO_READ_NOTIFICATIONS);
			return this;
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder EDITCONTENTMODEL() {
			set.add(EDITCONTENTMODEL);
			return this;
		}

		public Builder EDITINTERFACE() {
			set.add(EDITINTERFACE);
			return this;
		}

		public Builder EDITMYOPTIONS() {
			set.add(EDITMYOPTIONS);
			return this;
		}

		public Builder EDITMYPRIVATEINFO() {
			set.add(EDITMYPRIVATEINFO);
			return this;
		}

		public Builder EDITMYUSERCSS() {
			set.add(EDITMYUSERCSS);
			return this;
		}

		public Builder EDITMYUSERJS() {
			set.add(EDITMYUSERJS);
			return this;
		}

		public Builder EDITMYUSERJSON() {
			set.add(EDITMYUSERJSON);
			return this;
		}

		public Builder EDITMYUSERJSREDIRECT() {
			set.add(EDITMYUSERJSREDIRECT);
			return this;
		}

		public Builder EDITMYWATCHLIST() {
			set.add(EDITMYWATCHLIST);
			return this;
		}

		public Builder EDITPROTECTED() {
			set.add(EDITPROTECTED);
			return this;
		}

		public Builder EDITRESTRICTEDFIELDS() {
			set.add(EDITRESTRICTEDFIELDS);
			return this;
		}

		public Builder EDITSEMIPROTECTED() {
			set.add(EDITSEMIPROTECTED);
			return this;
		}

		public Builder EDITSITECSS() {
			set.add(EDITSITECSS);
			return this;
		}

		public Builder EDITSITEJS() {
			set.add(EDITSITEJS);
			return this;
		}

		public Builder EDITSITEJSON() {
			set.add(EDITSITEJSON);
			return this;
		}

		public Builder EDITUSERCSS() {
			set.add(EDITUSERCSS);
			return this;
		}

		public Builder EDITUSERJS() {
			set.add(EDITUSERJS);
			return this;
		}

		public Builder EDITUSERJSON() {
			set.add(EDITUSERJSON);
			return this;
		}

		public Builder EDITWIDGETS() {
			set.add(EDITWIDGETS);
			return this;
		}

		public Builder EMBEDVIDEO_REFRESHMETADATA() {
			set.add(EMBEDVIDEO_REFRESHMETADATA);
			return this;
		}

		public Builder HIDEUSER() {
			set.add(HIDEUSER);
			return this;
		}

		public Builder IMPORT() {
			set.add(IMPORT);
			return this;
		}

		public Builder IMPORTUPLOAD() {
			set.add(IMPORTUPLOAD);
			return this;
		}

		public Builder INTERWIKI() {
			set.add(INTERWIKI);
			return this;
		}

		public Builder IPBLOCK_EXEMPT() {
			set.add(IPBLOCK_EXEMPT);
			return this;
		}

		public Builder LINKPURGE() {
			set.add(LINKPURGE);
			return this;
		}

		public Builder LOGENTRYIMPORT() {
			set.add(LOGENTRYIMPORT);
			return this;
		}

		public Builder LOOKUPCREDENTIALS() {
			set.add(LOOKUPCREDENTIALS);
			return this;
		}

		public Builder LOOKUPUSERBYEMAIL() {
			set.add(LOOKUPUSERBYEMAIL);
			return this;
		}

		public Builder MAILPASSWORD() {
			set.add(MAILPASSWORD);
			return this;
		}

		public Builder MANAGE_ALL_PUSH_SUBSCRIPTIONS() {
			set.add(MANAGE_ALL_PUSH_SUBSCRIPTIONS);
			return this;
		}

		public Builder MANAGECHANGETAGS() {
			set.add(MANAGECHANGETAGS);
			return this;
		}

		public Builder MARKBOTEDITS() {
			set.add(MARKBOTEDITS);
			return this;
		}

		public Builder MERGEHISTORY() {
			set.add(MERGEHISTORY);
			return this;
		}

		public Builder MINOREDIT() {
			set.add(MINOREDIT);
			return this;
		}

		public Builder MOVE() {
			set.add(MOVE);
			return this;
		}

		public Builder MOVE_CATEGORYPAGES() {
			set.add(MOVE_CATEGORYPAGES);
			return this;
		}

		public Builder MOVE_ROOTUSERPAGES() {
			set.add(MOVE_ROOTUSERPAGES);
			return this;
		}

		public Builder MOVE_SUBPAGES() {
			set.add(MOVE_SUBPAGES);
			return this;
		}

		public Builder MOVEFILE() {
			set.add(MOVEFILE);
			return this;
		}

		public Builder MULTIPAGEEDIT() {
			set.add(MULTIPAGEEDIT);
			return this;
		}

		public Builder MWOAUTHMANAGECONSUMER() {
			set.add(MWOAUTHMANAGECONSUMER);
			return this;
		}

		public Builder MWOAUTHMANAGEMYGRANTS() {
			set.add(MWOAUTHMANAGEMYGRANTS);
			return this;
		}

		public Builder MWOAUTHPROPOSECONSUMER() {
			set.add(MWOAUTHPROPOSECONSUMER);
			return this;
		}

		public Builder MWOAUTHSUPPRESS() {
			set.add(MWOAUTHSUPPRESS);
			return this;
		}

		public Builder MWOAUTHUPDATEOWNCONSUMER() {
			set.add(MWOAUTHUPDATEOWNCONSUMER);
			return this;
		}

		public Builder MWOAUTHVIEWPRIVATE() {
			set.add(MWOAUTHVIEWPRIVATE);
			return this;
		}

		public Builder MWOAUTHVIEWSUPPRESSED() {
			set.add(MWOAUTHVIEWSUPPRESSED);
			return this;
		}

		public Builder NOMINORNEWTALK() {
			set.add(NOMINORNEWTALK);
			return this;
		}

		public Builder NORATELIMIT() {
			set.add(NORATELIMIT);
			return this;
		}

		public Builder NUKE() {
			set.add(NUKE);
			return this;
		}

		public Builder OVERRIDE_EXPORT_DEPTH() {
			set.add(OVERRIDE_EXPORT_DEPTH);
			return this;
		}

		public Builder PAGELANG() {
			set.add(PAGELANG);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder PATROLMARKS() {
			set.add(PATROLMARKS);
			return this;
		}

		public Builder PROTECT() {
			set.add(PROTECT);
			return this;
		}

		public Builder PURGE() {
			set.add(PURGE);
			return this;
		}

		public Builder READ() {
			set.add(READ);
			return this;
		}

		public Builder RENAMEUSER() {
			set.add(RENAMEUSER);
			return this;
		}

		public Builder RENDERFILE() {
			set.add(RENDERFILE);
			return this;
		}

		public Builder RENDERFILE_NONSTANDARD() {
			set.add(RENDERFILE_NONSTANDARD);
			return this;
		}

		public Builder REQUESTIPS() {
			set.add(REQUESTIPS);
			return this;
		}

		public Builder REUPLOAD() {
			set.add(REUPLOAD);
			return this;
		}

		public Builder REUPLOAD_OWN() {
			set.add(REUPLOAD_OWN);
			return this;
		}

		public Builder REUPLOAD_SHARED() {
			set.add(REUPLOAD_SHARED);
			return this;
		}

		public Builder ROLLBACK() {
			set.add(ROLLBACK);
			return this;
		}

		public Builder SENDEMAIL() {
			set.add(SENDEMAIL);
			return this;
		}

		public Builder SITEADMIN() {
			set.add(SITEADMIN);
			return this;
		}

		public Builder SKIPCAPTCHA() {
			set.add(SKIPCAPTCHA);
			return this;
		}

		public Builder SMW_ADMIN() {
			set.add(SMW_ADMIN);
			return this;
		}

		public Builder SMW_PAGEEDIT() {
			set.add(SMW_PAGEEDIT);
			return this;
		}

		public Builder SMW_PATTERNEDIT() {
			set.add(SMW_PATTERNEDIT);
			return this;
		}

		public Builder SMW_SCHEMAEDIT() {
			set.add(SMW_SCHEMAEDIT);
			return this;
		}

		public Builder SMW_VIEWEDITPAGEINFO() {
			set.add(SMW_VIEWEDITPAGEINFO);
			return this;
		}

		public Builder SMW_VIEWENTITYASSOCIATEDREVISIONMISMATCH() {
			set.add(SMW_VIEWENTITYASSOCIATEDREVISIONMISMATCH);
			return this;
		}

		public Builder SMW_VIEWJOBQUEUEWATCHLIST() {
			set.add(SMW_VIEWJOBQUEUEWATCHLIST);
			return this;
		}

		public Builder STASHBASEHTML() {
			set.add(STASHBASEHTML);
			return this;
		}

		public Builder STASHEDIT() {
			set.add(STASHEDIT);
			return this;
		}

		public Builder SUPPRESSIONLOG() {
			set.add(SUPPRESSIONLOG);
			return this;
		}

		public Builder SUPPRESSREDIRECT() {
			set.add(SUPPRESSREDIRECT);
			return this;
		}

		public Builder SUPPRESSREVISION() {
			set.add(SUPPRESSREVISION);
			return this;
		}

		public Builder THANKS_NOTIFICATION() {
			set.add(THANKS_NOTIFICATION);
			return this;
		}

		public Builder UNBLOCKSELF() {
			set.add(UNBLOCKSELF);
			return this;
		}

		public Builder UNDELETE() {
			set.add(UNDELETE);
			return this;
		}

		public Builder UNWATCHEDPAGES() {
			set.add(UNWATCHEDPAGES);
			return this;
		}

		public Builder UPLOAD() {
			set.add(UPLOAD);
			return this;
		}

		public Builder UPLOAD_BY_URL() {
			set.add(UPLOAD_BY_URL);
			return this;
		}

		public Builder USERMERGE() {
			set.add(USERMERGE);
			return this;
		}

		public Builder USERRIGHTS() {
			set.add(USERRIGHTS);
			return this;
		}

		public Builder USERRIGHTS_INTERWIKI() {
			set.add(USERRIGHTS_INTERWIKI);
			return this;
		}

		public Builder VIEWEDITTAB() {
			set.add(VIEWEDITTAB);
			return this;
		}

		public Builder VIEWMYPRIVATEINFO() {
			set.add(VIEWMYPRIVATEINFO);
			return this;
		}

		public Builder VIEWMYWATCHLIST() {
			set.add(VIEWMYWATCHLIST);
			return this;
		}

		public Builder VIEWSUPPRESSED() {
			set.add(VIEWSUPPRESSED);
			return this;
		}
	}
}
