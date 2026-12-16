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

/** Which metadata to return. */
@Getter
@RequiredArgsConstructor
public enum QuerySearchInfo {
	REWRITTENQUERY("rewrittenquery", Site.SET_ALL),
	SUGGESTION("suggestion", Site.SET_ALL),
	TOTALHITS("totalhits", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QuerySearchInfo> set = EnumSet.noneOf(QuerySearchInfo.class);

		public QuerySearchInfo[] build() {
			return set.toArray(QuerySearchInfo[]::new);
		}

		public Builder REWRITTENQUERY() {
			set.add(REWRITTENQUERY);
			return this;
		}

		public Builder SUGGESTION() {
			set.add(SUGGESTION);
			return this;
		}

		public Builder TOTALHITS() {
			set.add(TOTALHITS);
			return this;
		}
	}
}
