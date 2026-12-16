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

/** Which properties to get: */
@Getter
@RequiredArgsConstructor
public enum QueryLangbacklinksProp {
	LLLANG("lllang", Site.SET_ALL),
	LLTITLE("lltitle", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLangbacklinksProp> set = EnumSet.noneOf(QueryLangbacklinksProp.class);

		public QueryLangbacklinksProp[] build() {
			return set.toArray(QueryLangbacklinksProp[]::new);
		}

		public Builder LLLANG() {
			set.add(LLLANG);
			return this;
		}

		public Builder LLTITLE() {
			set.add(LLTITLE);
			return this;
		}
	}
}
