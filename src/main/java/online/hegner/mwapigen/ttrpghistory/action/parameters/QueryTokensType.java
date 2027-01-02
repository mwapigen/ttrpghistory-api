package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Types of token to request. */
public enum QueryTokensType {
	CREATEACCOUNT("createaccount", Site.SET_ALL),
	CSRF("csrf", Site.SET_ALL),
	LOGIN("login", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	ROLLBACK("rollback", Site.SET_ALL),
	USERRIGHTS("userrights", Site.SET_ALL),
	WATCH("watch", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTokensType> set = EnumSet.noneOf(QueryTokensType.class);

		public QueryTokensType[] build() {
			return set.toArray(QueryTokensType[]::new);
		}

		public Builder CREATEACCOUNT() {
			set.add(CREATEACCOUNT);
			return this;
		}

		public Builder CSRF() {
			set.add(CSRF);
			return this;
		}

		public Builder LOGIN() {
			set.add(LOGIN);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder ROLLBACK() {
			set.add(ROLLBACK);
			return this;
		}

		public Builder USERRIGHTS() {
			set.add(USERRIGHTS);
			return this;
		}

		public Builder WATCH() {
			set.add(WATCH);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryTokensType(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
