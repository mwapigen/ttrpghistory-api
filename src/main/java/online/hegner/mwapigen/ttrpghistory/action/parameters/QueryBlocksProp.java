package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which properties to get: */
public enum QueryBlocksProp {
	BY("by", Site.SET_ALL),
	BYID("byid", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	ID("id", Site.SET_ALL),
	RANGE("range", Site.SET_ALL),
	REASON("reason", Site.SET_ALL),
	RESTRICTIONS("restrictions", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryBlocksProp> set = EnumSet.noneOf(QueryBlocksProp.class);

		public QueryBlocksProp[] build() {
			return set.toArray(QueryBlocksProp[]::new);
		}

		public Builder BY() {
			set.add(BY);
			return this;
		}

		public Builder BYID() {
			set.add(BYID);
			return this;
		}

		public Builder EXPIRY() {
			set.add(EXPIRY);
			return this;
		}

		public Builder FLAGS() {
			set.add(FLAGS);
			return this;
		}

		public Builder ID() {
			set.add(ID);
			return this;
		}

		public Builder RANGE() {
			set.add(RANGE);
			return this;
		}

		public Builder REASON() {
			set.add(REASON);
			return this;
		}

		public Builder RESTRICTIONS() {
			set.add(RESTRICTIONS);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder USER() {
			set.add(USER);
			return this;
		}

		public Builder USERID() {
			set.add(USERID);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryBlocksProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
