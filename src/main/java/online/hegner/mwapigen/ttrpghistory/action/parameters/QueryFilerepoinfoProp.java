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

/** Which repository properties to get (properties available may vary on other wikis). */
@Getter
@RequiredArgsConstructor
public enum QueryFilerepoinfoProp {
	APIURL("apiurl", Site.SET_ALL),
	ARTICLEPATH("articlepath", Site.SET_ALL),
	CANUPLOAD("canUpload", Site.SET_ALL),
	DESCRIPTIONCACHEEXPIRY("descriptionCacheExpiry", Site.SET_ALL),
	DISPLAYNAME("displayname", Site.SET_ALL),
	FAVICON("favicon", Site.SET_ALL),
	FETCHDESCRIPTION("fetchDescription", Site.SET_ALL),
	INITIALCAPITAL("initialCapital", Site.SET_ALL),
	LOCAL("local", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	ROOTURL("rootUrl", Site.SET_ALL),
	SCRIPTDIRURL("scriptDirUrl", Site.SET_ALL),
	SERVER("server", Site.SET_ALL),
	THUMBURL("thumbUrl", Site.SET_ALL),
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryFilerepoinfoProp> set = EnumSet.noneOf(QueryFilerepoinfoProp.class);

		public QueryFilerepoinfoProp[] build() {
			return set.toArray(QueryFilerepoinfoProp[]::new);
		}

		public Builder APIURL() {
			set.add(APIURL);
			return this;
		}

		public Builder ARTICLEPATH() {
			set.add(ARTICLEPATH);
			return this;
		}

		public Builder CANUPLOAD() {
			set.add(CANUPLOAD);
			return this;
		}

		public Builder DESCRIPTIONCACHEEXPIRY() {
			set.add(DESCRIPTIONCACHEEXPIRY);
			return this;
		}

		public Builder DISPLAYNAME() {
			set.add(DISPLAYNAME);
			return this;
		}

		public Builder FAVICON() {
			set.add(FAVICON);
			return this;
		}

		public Builder FETCHDESCRIPTION() {
			set.add(FETCHDESCRIPTION);
			return this;
		}

		public Builder INITIALCAPITAL() {
			set.add(INITIALCAPITAL);
			return this;
		}

		public Builder LOCAL() {
			set.add(LOCAL);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder ROOTURL() {
			set.add(ROOTURL);
			return this;
		}

		public Builder SCRIPTDIRURL() {
			set.add(SCRIPTDIRURL);
			return this;
		}

		public Builder SERVER() {
			set.add(SERVER);
			return this;
		}

		public Builder THUMBURL() {
			set.add(THUMBURL);
			return this;
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}
