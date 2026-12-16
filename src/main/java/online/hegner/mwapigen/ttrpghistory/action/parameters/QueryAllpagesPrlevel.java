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

/** Filter protections based on protection level (must be used with apprtype= parameter). */
@Getter
@RequiredArgsConstructor
public enum QueryAllpagesPrlevel {
	EMPTY("", Site.SET_ALL),
	AUTOCONFIRMED("autoconfirmed", Site.SET_ALL),
	EDIT_SENSITIVE("edit-sensitive", Site.SET_ALL),
	SYSOP("sysop", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllpagesPrlevel> set = EnumSet.noneOf(QueryAllpagesPrlevel.class);

		public QueryAllpagesPrlevel[] build() {
			return set.toArray(QueryAllpagesPrlevel[]::new);
		}

		public Builder EMPTY() {
			set.add(EMPTY);
			return this;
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
