package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/**
 * Show only items that meet these criteria. For example, to see only indefinite blocks on IP
 * addresses, set <kbd>bkshow=ip|!temp</kbd>.
 */
public enum QueryBlocksShow {
	NOT_ACCOUNT("!account", Site.SET_ALL),
	NOT_IP("!ip", Site.SET_ALL),
	NOT_RANGE("!range", Site.SET_ALL),
	NOT_TEMP("!temp", Site.SET_ALL),
	ACCOUNT("account", Site.SET_ALL),
	IP("ip", Site.SET_ALL),
	RANGE("range", Site.SET_ALL),
	TEMP("temp", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryBlocksShow> set = EnumSet.noneOf(QueryBlocksShow.class);

		public QueryBlocksShow[] build() {
			return set.toArray(QueryBlocksShow[]::new);
		}

		public Builder NOT_ACCOUNT() {
			set.add(NOT_ACCOUNT);
			return this;
		}

		public Builder NOT_IP() {
			set.add(NOT_IP);
			return this;
		}

		public Builder NOT_RANGE() {
			set.add(NOT_RANGE);
			return this;
		}

		public Builder NOT_TEMP() {
			set.add(NOT_TEMP);
			return this;
		}

		public Builder ACCOUNT() {
			set.add(ACCOUNT);
			return this;
		}

		public Builder IP() {
			set.add(IP);
			return this;
		}

		public Builder RANGE() {
			set.add(RANGE);
			return this;
		}

		public Builder TEMP() {
			set.add(TEMP);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryBlocksShow(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
