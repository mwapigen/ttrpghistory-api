package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which additional properties to get: */
public enum QueryWatchlistProp {
	COMMENT("comment", Site.SET_ALL),
	EXPIRY("expiry", Site.SET_ALL),
	FLAGS("flags", Site.SET_ALL),
	IDS("ids", Site.SET_ALL),
	LOGINFO("loginfo", Site.SET_ALL),
	NOTIFICATIONTIMESTAMP("notificationtimestamp", Site.SET_ALL),
	PARSEDCOMMENT("parsedcomment", Site.SET_ALL),
	PATROL("patrol", Site.SET_ALL),
	SIZES("sizes", Site.SET_ALL),
	TAGS("tags", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	USER("user", Site.SET_ALL),
	USERID("userid", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryWatchlistProp> set = EnumSet.noneOf(QueryWatchlistProp.class);

		public QueryWatchlistProp[] build() {
			return set.toArray(QueryWatchlistProp[]::new);
		}

		public Builder COMMENT() {
			set.add(COMMENT);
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

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder LOGINFO() {
			set.add(LOGINFO);
			return this;
		}

		public Builder NOTIFICATIONTIMESTAMP() {
			set.add(NOTIFICATIONTIMESTAMP);
			return this;
		}

		public Builder PARSEDCOMMENT() {
			set.add(PARSEDCOMMENT);
			return this;
		}

		public Builder PATROL() {
			set.add(PATROL);
			return this;
		}

		public Builder SIZES() {
			set.add(SIZES);
			return this;
		}

		public Builder TAGS() {
			set.add(TAGS);
			return this;
		}

		public Builder TIMESTAMP() {
			set.add(TIMESTAMP);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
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

	private QueryWatchlistProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
