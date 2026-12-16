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

/** Type of data to extract */
@Getter
@RequiredArgsConstructor
public enum QueryCirrusbuilddocBuilders {
	CONTENT("content", Site.SET_ALL),
	LINKS("links", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCirrusbuilddocBuilders> set =
				EnumSet.noneOf(QueryCirrusbuilddocBuilders.class);

		public QueryCirrusbuilddocBuilders[] build() {
			return set.toArray(QueryCirrusbuilddocBuilders[]::new);
		}

		public Builder CONTENT() {
			set.add(CONTENT);
			return this;
		}

		public Builder LINKS() {
			set.add(LINKS);
			return this;
		}
	}
}
