package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Only list titles with these protection levels. */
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

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryProtectedtitlesLevel(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
