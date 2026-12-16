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

/** Which additional properties to get: */
@Getter
@RequiredArgsConstructor
public enum QueryWatchlistrawProp {
	CHANGED("changed", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWatchlistrawProp> set = EnumSet.noneOf(QueryWatchlistrawProp.class);

		public QueryWatchlistrawProp[] build() {
			return set.toArray(QueryWatchlistrawProp[]::new);
		}

		public Builder CHANGED() {
			set.add(CHANGED);
			return this;
		}
	}
}
