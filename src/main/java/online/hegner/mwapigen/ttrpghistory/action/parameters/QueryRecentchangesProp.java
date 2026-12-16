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

/** Include additional pieces of information: */
@Getter
@RequiredArgsConstructor
public enum QueryRecentchangesProp {
	COMMENT("comment", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	LOGINFO("loginfo", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	PATROLLED("patrolled", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL),
	SHA1("sha1", Site.SET_ALL),
	SIZES("sizes", Site.SET_ALL),
	TAGS("tags", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRecentchangesProp> set = EnumSet.noneOf(QueryRecentchangesProp.class);

		public QueryRecentchangesProp[] build() {
			return set.toArray(QueryRecentchangesProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder FLAGS() {
			set.add(FLAGS);
			return this;
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder LOGINFO() {
			set.add(LOGINFO);
			return this;
		}

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
			return this;
		}

		public Builder PATROLLED() {
			set.add(PATROLLED);
			return this;
		}

		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}

		public Builder SHA1() {
			set.add(SHA1);
			return this;
		}

		public Builder SIZES() {
			set.add(SIZES);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}

		public Builder USERID() {
			set.add(USERID);
			return this;
		}
	}
}
