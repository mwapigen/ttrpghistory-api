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

/** Which kind of categories to show. */
@Getter
@RequiredArgsConstructor
public enum QueryCategoriesShow {
	NOT_HIDDEN("!hidden", Site.SET_ALL),
	HIDDEN("hidden", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategoriesShow> set = EnumSet.noneOf(QueryCategoriesShow.class);

		public QueryCategoriesShow[] build() {
			return set.toArray(QueryCategoriesShow[]::new);
		}

		public Builder NOT_HIDDEN() {
			set.add(NOT_HIDDEN);
			return this;
		}

		public Builder HIDDEN() {
			set.add(HIDDEN);
			return this;
		}
	}
}
