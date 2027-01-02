package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which metadata to return. */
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

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QuerySearchInfo(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
