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

/** What to unhide for each revision. */
@Getter
@RequiredArgsConstructor
public enum RevisiondeleteShow {
	COMMENT("comment", Site.SET_ALL),
	CONTENT("content", Site.SET_ALL),
	USER("user", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<RevisiondeleteShow> set = EnumSet.noneOf(RevisiondeleteShow.class);

		public RevisiondeleteShow[] build() {
			return set.toArray(RevisiondeleteShow[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
			return this;
		}

		public Builder CONTENT() {
			set.add(CONTENT);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}
	}
}
