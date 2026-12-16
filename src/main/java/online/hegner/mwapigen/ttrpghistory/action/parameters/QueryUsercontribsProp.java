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
public enum QueryUsercontribsProp {
	COMMENT("comment", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	PATROLLED("patrolled", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	SIZEDIFF("sizediff", Site.SET_ALL),
	TAGS("tags", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryUsercontribsProp> set = EnumSet.noneOf(QueryUsercontribsProp.class);

		public QueryUsercontribsProp[] build() {
			return set.toArray(QueryUsercontribsProp[]::new);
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

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
			return this;
		}

		public Builder PATROLLED() {
			set.add(PATROLLED);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
			return this;
		}

		public Builder SIZEDIFF() {
			set.add(SIZEDIFF);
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
	}
}
