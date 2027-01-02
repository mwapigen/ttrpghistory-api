package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import java.util.ArrayList;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.action.modules.Acquiretempusername;
import online.hegner.mwapigen.ttrpghistory.action.modules.Ask;
import online.hegner.mwapigen.ttrpghistory.action.modules.Askargs;
import online.hegner.mwapigen.ttrpghistory.action.modules.Block;
import online.hegner.mwapigen.ttrpghistory.action.modules.Changeauthenticationdata;
import online.hegner.mwapigen.ttrpghistory.action.modules.Changecontentmodel;
import online.hegner.mwapigen.ttrpghistory.action.modules.Checktoken;
import online.hegner.mwapigen.ttrpghistory.action.modules.CirrusConfigDump;
import online.hegner.mwapigen.ttrpghistory.action.modules.CirrusMappingDump;
import online.hegner.mwapigen.ttrpghistory.action.modules.CirrusProfilesDump;
import online.hegner.mwapigen.ttrpghistory.action.modules.CirrusSettingsDump;
import online.hegner.mwapigen.ttrpghistory.action.modules.Clearhasmsg;
import online.hegner.mwapigen.ttrpghistory.action.modules.Clientlogin;
import online.hegner.mwapigen.ttrpghistory.action.modules.Compare;
import online.hegner.mwapigen.ttrpghistory.action.modules.Createaccount;
import online.hegner.mwapigen.ttrpghistory.action.modules.Delete;
import online.hegner.mwapigen.ttrpghistory.action.modules.Discussiontoolsedit;
import online.hegner.mwapigen.ttrpghistory.action.modules.Discussiontoolsfindcomment;
import online.hegner.mwapigen.ttrpghistory.action.modules.Discussiontoolsgetsubscriptions;
import online.hegner.mwapigen.ttrpghistory.action.modules.Discussiontoolssubscribe;
import online.hegner.mwapigen.ttrpghistory.action.modules.Discussiontoolsthank;
import online.hegner.mwapigen.ttrpghistory.action.modules.Echocreateevent;
import online.hegner.mwapigen.ttrpghistory.action.modules.Echomarkread;
import online.hegner.mwapigen.ttrpghistory.action.modules.Echomarkseen;
import online.hegner.mwapigen.ttrpghistory.action.modules.Echomute;
import online.hegner.mwapigen.ttrpghistory.action.modules.Edit;
import online.hegner.mwapigen.ttrpghistory.action.modules.Emailuser;
import online.hegner.mwapigen.ttrpghistory.action.modules.Embedvideo;
import online.hegner.mwapigen.ttrpghistory.action.modules.Expandtemplates;
import online.hegner.mwapigen.ttrpghistory.action.modules.Feedcontributions;
import online.hegner.mwapigen.ttrpghistory.action.modules.Feedrecentchanges;
import online.hegner.mwapigen.ttrpghistory.action.modules.Feedwatchlist;
import online.hegner.mwapigen.ttrpghistory.action.modules.Filerevert;
import online.hegner.mwapigen.ttrpghistory.action.modules.Help;
import online.hegner.mwapigen.ttrpghistory.action.modules.Imagerotate;
import online.hegner.mwapigen.ttrpghistory.action.modules.Import;
import online.hegner.mwapigen.ttrpghistory.action.modules.Linkaccount;
import online.hegner.mwapigen.ttrpghistory.action.modules.Login;
import online.hegner.mwapigen.ttrpghistory.action.modules.Logout;
import online.hegner.mwapigen.ttrpghistory.action.modules.Managetags;
import online.hegner.mwapigen.ttrpghistory.action.modules.Mergehistory;
import online.hegner.mwapigen.ttrpghistory.action.modules.Move;
import online.hegner.mwapigen.ttrpghistory.action.modules.Opensearch;
import online.hegner.mwapigen.ttrpghistory.action.modules.Options;
import online.hegner.mwapigen.ttrpghistory.action.modules.Paraminfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.Parse;
import online.hegner.mwapigen.ttrpghistory.action.modules.Patrol;
import online.hegner.mwapigen.ttrpghistory.action.modules.Pfautocomplete;
import online.hegner.mwapigen.ttrpghistory.action.modules.Pfautoedit;
import online.hegner.mwapigen.ttrpghistory.action.modules.Protect;
import online.hegner.mwapigen.ttrpghistory.action.modules.Purge;
import online.hegner.mwapigen.ttrpghistory.action.modules.Query;
import online.hegner.mwapigen.ttrpghistory.action.modules.Removeauthenticationdata;
import online.hegner.mwapigen.ttrpghistory.action.modules.Resetpassword;
import online.hegner.mwapigen.ttrpghistory.action.modules.Revisiondelete;
import online.hegner.mwapigen.ttrpghistory.action.modules.Rollback;
import online.hegner.mwapigen.ttrpghistory.action.modules.Rsd;
import online.hegner.mwapigen.ttrpghistory.action.modules.Setnotificationtimestamp;
import online.hegner.mwapigen.ttrpghistory.action.modules.Setpagelanguage;
import online.hegner.mwapigen.ttrpghistory.action.modules.Smwbrowse;
import online.hegner.mwapigen.ttrpghistory.action.modules.Smwinfo;
import online.hegner.mwapigen.ttrpghistory.action.modules.Smwtask;
import online.hegner.mwapigen.ttrpghistory.action.modules.Tag;
import online.hegner.mwapigen.ttrpghistory.action.modules.Templatedata;
import online.hegner.mwapigen.ttrpghistory.action.modules.Thank;
import online.hegner.mwapigen.ttrpghistory.action.modules.Unblock;
import online.hegner.mwapigen.ttrpghistory.action.modules.Undelete;
import online.hegner.mwapigen.ttrpghistory.action.modules.Unlinkaccount;
import online.hegner.mwapigen.ttrpghistory.action.modules.Upload;
import online.hegner.mwapigen.ttrpghistory.action.modules.Userbymail;
import online.hegner.mwapigen.ttrpghistory.action.modules.Userrights;
import online.hegner.mwapigen.ttrpghistory.action.modules.Validatepassword;
import online.hegner.mwapigen.ttrpghistory.action.modules.VeforallParsoidUtils;
import online.hegner.mwapigen.ttrpghistory.action.modules.Watch;

/** Which action to perform. */
public enum MainAction {
	ACQUIRETEMPUSERNAME("acquiretempusername", Acquiretempusername.class, Site.SET_ALL),
	ASK("ask", Ask.class, Site.SET_ALL),
	ASKARGS("askargs", Askargs.class, Site.SET_ALL),
	BLOCK("block", Block.class, Site.SET_ALL),
	CHANGEAUTHENTICATIONDATA(
			"changeauthenticationdata", Changeauthenticationdata.class, Site.SET_ALL),
	CHANGECONTENTMODEL("changecontentmodel", Changecontentmodel.class, Site.SET_ALL),
	CHECKTOKEN("checktoken", Checktoken.class, Site.SET_ALL),
	CIRRUS_CONFIG_DUMP("cirrus-config-dump", CirrusConfigDump.class, Site.SET_ALL),
	CIRRUS_MAPPING_DUMP("cirrus-mapping-dump", CirrusMappingDump.class, Site.SET_ALL),
	CIRRUS_PROFILES_DUMP("cirrus-profiles-dump", CirrusProfilesDump.class, Site.SET_ALL),
	CIRRUS_SETTINGS_DUMP("cirrus-settings-dump", CirrusSettingsDump.class, Site.SET_ALL),
	CLEARHASMSG("clearhasmsg", Clearhasmsg.class, Site.SET_ALL),
	CLIENTLOGIN("clientlogin", Clientlogin.class, Site.SET_ALL),
	COMPARE("compare", Compare.class, Site.SET_ALL),
	CREATEACCOUNT("createaccount", Createaccount.class, Site.SET_ALL),
	DELETE("delete", Delete.class, Site.SET_ALL),
	DISCUSSIONTOOLSEDIT("discussiontoolsedit", Discussiontoolsedit.class, Site.SET_ALL),
	DISCUSSIONTOOLSFINDCOMMENT(
			"discussiontoolsfindcomment", Discussiontoolsfindcomment.class, Site.SET_ALL),
	DISCUSSIONTOOLSGETSUBSCRIPTIONS(
			"discussiontoolsgetsubscriptions", Discussiontoolsgetsubscriptions.class, Site.SET_ALL),
	DISCUSSIONTOOLSSUBSCRIBE(
			"discussiontoolssubscribe", Discussiontoolssubscribe.class, Site.SET_ALL),
	DISCUSSIONTOOLSTHANK("discussiontoolsthank", Discussiontoolsthank.class, Site.SET_ALL),
	ECHOCREATEEVENT("echocreateevent", Echocreateevent.class, Site.SET_ALL),
	ECHOMARKREAD("echomarkread", Echomarkread.class, Site.SET_ALL),
	ECHOMARKSEEN("echomarkseen", Echomarkseen.class, Site.SET_ALL),
	ECHOMUTE("echomute", Echomute.class, Site.SET_ALL),
	EDIT("edit", Edit.class, Site.SET_ALL),
	EMAILUSER("emailuser", Emailuser.class, Site.SET_ALL),
	EMBEDVIDEO("embedvideo", Embedvideo.class, Site.SET_ALL),
	EXPANDTEMPLATES("expandtemplates", Expandtemplates.class, Site.SET_ALL),
	FEEDCONTRIBUTIONS("feedcontributions", Feedcontributions.class, Site.SET_ALL),
	FEEDRECENTCHANGES("feedrecentchanges", Feedrecentchanges.class, Site.SET_ALL),
	FEEDWATCHLIST("feedwatchlist", Feedwatchlist.class, Site.SET_ALL),
	FILEREVERT("filerevert", Filerevert.class, Site.SET_ALL),
	HELP("help", Help.class, Site.SET_ALL),
	IMAGEROTATE("imagerotate", Imagerotate.class, Site.SET_ALL),
	IMPORT("import", Import.class, Site.SET_ALL),
	LINKACCOUNT("linkaccount", Linkaccount.class, Site.SET_ALL),
	LOGIN("login", Login.class, Site.SET_ALL),
	LOGOUT("logout", Logout.class, Site.SET_ALL),
	MANAGETAGS("managetags", Managetags.class, Site.SET_ALL),
	MERGEHISTORY("mergehistory", Mergehistory.class, Site.SET_ALL),
	MOVE("move", Move.class, Site.SET_ALL),
	OPENSEARCH("opensearch", Opensearch.class, Site.SET_ALL),
	OPTIONS("options", Options.class, Site.SET_ALL),
	PARAMINFO("paraminfo", Paraminfo.class, Site.SET_ALL),
	PARSE("parse", Parse.class, Site.SET_ALL),
	PATROL("patrol", Patrol.class, Site.SET_ALL),
	PFAUTOCOMPLETE("pfautocomplete", Pfautocomplete.class, Site.SET_ALL),
	PFAUTOEDIT("pfautoedit", Pfautoedit.class, Site.SET_ALL),
	PROTECT("protect", Protect.class, Site.SET_ALL),
	PURGE("purge", Purge.class, Site.SET_ALL),
	QUERY("query", Query.class, Site.SET_ALL),
	REMOVEAUTHENTICATIONDATA(
			"removeauthenticationdata", Removeauthenticationdata.class, Site.SET_ALL),
	RESETPASSWORD("resetpassword", Resetpassword.class, Site.SET_ALL),
	REVISIONDELETE("revisiondelete", Revisiondelete.class, Site.SET_ALL),
	ROLLBACK("rollback", Rollback.class, Site.SET_ALL),
	RSD("rsd", Rsd.class, Site.SET_ALL),
	SETNOTIFICATIONTIMESTAMP(
			"setnotificationtimestamp", Setnotificationtimestamp.class, Site.SET_ALL),
	SETPAGELANGUAGE("setpagelanguage", Setpagelanguage.class, Site.SET_ALL),
	SMWBROWSE("smwbrowse", Smwbrowse.class, Site.SET_ALL),
	SMWINFO("smwinfo", Smwinfo.class, Site.SET_ALL),
	SMWTASK("smwtask", Smwtask.class, Site.SET_ALL),
	TAG("tag", Tag.class, Site.SET_ALL),
	TEMPLATEDATA("templatedata", Templatedata.class, Site.SET_ALL),
	THANK("thank", Thank.class, Site.SET_ALL),
	UNBLOCK("unblock", Unblock.class, Site.SET_ALL),
	UNDELETE("undelete", Undelete.class, Site.SET_ALL),
	UNLINKACCOUNT("unlinkaccount", Unlinkaccount.class, Site.SET_ALL),
	UPLOAD("upload", Upload.class, Site.SET_ALL),
	USERBYMAIL("userbymail", Userbymail.class, Site.SET_ALL),
	USERRIGHTS("userrights", Userrights.class, Site.SET_ALL),
	VALIDATEPASSWORD("validatepassword", Validatepassword.class, Site.SET_ALL),
	VEFORALL_PARSOID_UTILS("veforall-parsoid-utils", VeforallParsoidUtils.class, Site.SET_ALL),
	WATCH("watch", Watch.class, Site.SET_ALL);
	private final String jsonValue;
	private final Class<? extends MainActionModule<?>> type;
	private final java.util.EnumSet<Site> supportedSites;

	public static sealed interface MainActionModule<RESPONSE extends ApiResponse>
			extends Module<RESPONSE>
			permits Acquiretempusername,
					Ask,
					Askargs,
					Block,
					Changeauthenticationdata,
					Changecontentmodel,
					Checktoken,
					CirrusConfigDump,
					CirrusMappingDump,
					CirrusProfilesDump,
					CirrusSettingsDump,
					Clearhasmsg,
					Clientlogin,
					Compare,
					Createaccount,
					Delete,
					Discussiontoolsedit,
					Discussiontoolsfindcomment,
					Discussiontoolsgetsubscriptions,
					Discussiontoolssubscribe,
					Discussiontoolsthank,
					Echocreateevent,
					Echomarkread,
					Echomarkseen,
					Echomute,
					Edit,
					Emailuser,
					Embedvideo,
					Expandtemplates,
					Feedcontributions,
					Feedrecentchanges,
					Feedwatchlist,
					Filerevert,
					Help,
					Imagerotate,
					Import,
					Linkaccount,
					Login,
					Logout,
					Managetags,
					Mergehistory,
					Move,
					Opensearch,
					Options,
					Paraminfo,
					Parse,
					Patrol,
					Pfautocomplete,
					Pfautoedit,
					Protect,
					Purge,
					Query,
					Removeauthenticationdata,
					Resetpassword,
					Revisiondelete,
					Rollback,
					Rsd,
					Setnotificationtimestamp,
					Setpagelanguage,
					Smwbrowse,
					Smwinfo,
					Smwtask,
					Tag,
					Templatedata,
					Thank,
					Unblock,
					Undelete,
					Unlinkaccount,
					Upload,
					Userbymail,
					Userrights,
					Validatepassword,
					VeforallParsoidUtils,
					Watch {}

	public static class MainActionSubmodule extends Submodule<MainAction, MainActionModule<?>> {
		public MainActionSubmodule(MainAction k, MainActionModule<?> v) {
			super(k, v);
		}
	}

	public static MainActionSubmodule createSubmodule(MainActionModule<?> module) {
		return new MainActionSubmodule(
				switch (module) {
					case Acquiretempusername g -> ACQUIRETEMPUSERNAME;
					case Ask g -> ASK;
					case Askargs g -> ASKARGS;
					case Block g -> BLOCK;
					case Changeauthenticationdata g -> CHANGEAUTHENTICATIONDATA;
					case Changecontentmodel g -> CHANGECONTENTMODEL;
					case Checktoken g -> CHECKTOKEN;
					case CirrusConfigDump g -> CIRRUS_CONFIG_DUMP;
					case CirrusMappingDump g -> CIRRUS_MAPPING_DUMP;
					case CirrusProfilesDump g -> CIRRUS_PROFILES_DUMP;
					case CirrusSettingsDump g -> CIRRUS_SETTINGS_DUMP;
					case Clearhasmsg g -> CLEARHASMSG;
					case Clientlogin g -> CLIENTLOGIN;
					case Compare g -> COMPARE;
					case Createaccount g -> CREATEACCOUNT;
					case Delete g -> DELETE;
					case Discussiontoolsedit g -> DISCUSSIONTOOLSEDIT;
					case Discussiontoolsfindcomment g -> DISCUSSIONTOOLSFINDCOMMENT;
					case Discussiontoolsgetsubscriptions g -> DISCUSSIONTOOLSGETSUBSCRIPTIONS;
					case Discussiontoolssubscribe g -> DISCUSSIONTOOLSSUBSCRIBE;
					case Discussiontoolsthank g -> DISCUSSIONTOOLSTHANK;
					case Echocreateevent g -> ECHOCREATEEVENT;
					case Echomarkread g -> ECHOMARKREAD;
					case Echomarkseen g -> ECHOMARKSEEN;
					case Echomute g -> ECHOMUTE;
					case Edit g -> EDIT;
					case Emailuser g -> EMAILUSER;
					case Embedvideo g -> EMBEDVIDEO;
					case Expandtemplates g -> EXPANDTEMPLATES;
					case Feedcontributions g -> FEEDCONTRIBUTIONS;
					case Feedrecentchanges g -> FEEDRECENTCHANGES;
					case Feedwatchlist g -> FEEDWATCHLIST;
					case Filerevert g -> FILEREVERT;
					case Help g -> HELP;
					case Imagerotate g -> IMAGEROTATE;
					case Import g -> IMPORT;
					case Linkaccount g -> LINKACCOUNT;
					case Login g -> LOGIN;
					case Logout g -> LOGOUT;
					case Managetags g -> MANAGETAGS;
					case Mergehistory g -> MERGEHISTORY;
					case Move g -> MOVE;
					case Opensearch g -> OPENSEARCH;
					case Options g -> OPTIONS;
					case Paraminfo g -> PARAMINFO;
					case Parse g -> PARSE;
					case Patrol g -> PATROL;
					case Pfautocomplete g -> PFAUTOCOMPLETE;
					case Pfautoedit g -> PFAUTOEDIT;
					case Protect g -> PROTECT;
					case Purge g -> PURGE;
					case Query g -> QUERY;
					case Removeauthenticationdata g -> REMOVEAUTHENTICATIONDATA;
					case Resetpassword g -> RESETPASSWORD;
					case Revisiondelete g -> REVISIONDELETE;
					case Rollback g -> ROLLBACK;
					case Rsd g -> RSD;
					case Setnotificationtimestamp g -> SETNOTIFICATIONTIMESTAMP;
					case Setpagelanguage g -> SETPAGELANGUAGE;
					case Smwbrowse g -> SMWBROWSE;
					case Smwinfo g -> SMWINFO;
					case Smwtask g -> SMWTASK;
					case Tag g -> TAG;
					case Templatedata g -> TEMPLATEDATA;
					case Thank g -> THANK;
					case Unblock g -> UNBLOCK;
					case Undelete g -> UNDELETE;
					case Unlinkaccount g -> UNLINKACCOUNT;
					case Upload g -> UPLOAD;
					case Userbymail g -> USERBYMAIL;
					case Userrights g -> USERRIGHTS;
					case Validatepassword g -> VALIDATEPASSWORD;
					case VeforallParsoidUtils g -> VEFORALL_PARSOID_UTILS;
					case Watch g -> WATCH;
					default -> throw new IllegalArgumentException();
				},
				module);
	}

	public static List<MainActionSubmodule> createSubmodule(MainActionModule<?>... modules) {
		var result = new ArrayList<MainActionSubmodule>();
		for (var v : modules) {
			result.add(createSubmodule(v));
		}
		return result;
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public Class<? extends MainActionModule<?>> getType() {
		return this.type;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private MainAction(
			String jsonValue,
			Class<? extends MainActionModule<?>> type,
			java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.type = type;
		this.supportedSites = supportedSites;
	}
}
