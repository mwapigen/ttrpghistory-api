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

/** Which pieces of information to get. */
@Getter
@RequiredArgsConstructor
public enum CompareProp {
	COMMENT("comment", Site.SET_ALL),
	DIFF("diff", Site.SET_ALL),
	DIFFSIZE("diffsize", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	REL("rel", Site.SET_ALL),
	SIZE("size", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	USER("user", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CompareProp> set = EnumSet.noneOf(CompareProp.class);

		public CompareProp[] build() {
			return set.toArray(CompareProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder DIFF() {
			set.add(DIFF);
			return this;
		}

		public Builder DIFFSIZE() {
			set.add(DIFFSIZE);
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

		public Builder REL() {
			set.add(REL);
			return this;
		}

		public Builder SIZE() {
			set.add(SIZE);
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
	}
}
