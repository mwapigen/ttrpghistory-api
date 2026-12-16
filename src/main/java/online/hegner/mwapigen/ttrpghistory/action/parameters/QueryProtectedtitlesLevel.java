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

/** Only list titles with these protection levels. */
@Getter
@RequiredArgsConstructor
public enum QueryProtectedtitlesLevel {
	AUTOCONFIRMED("autoconfirmed", Site.SET_ALL),
	EDIT_SENSITIVE("edit-sensitive", Site.SET_ALL),
	SYSOP("sysop", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryProtectedtitlesLevel> set =
				EnumSet.noneOf(QueryProtectedtitlesLevel.class);

		public QueryProtectedtitlesLevel[] build() {
			return set.toArray(QueryProtectedtitlesLevel[]::new);
		}

		public Builder AUTOCONFIRMED() {
			set.add(AUTOCONFIRMED);
			return this;
		}

		public Builder EDIT_SENSITIVE() {
			set.add(EDIT_SENSITIVE);
			return this;
		}

		public Builder SYSOP() {
			set.add(SYSOP);
			return this;
		}
	}
}
