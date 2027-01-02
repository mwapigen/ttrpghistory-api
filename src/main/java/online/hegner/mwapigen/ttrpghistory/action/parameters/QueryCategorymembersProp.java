package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which pieces of information to include: */
public enum QueryCategorymembersProp {
	IDS("ids", Site.SET_ALL),
	SORTKEY("sortkey", Site.SET_ALL),
	SORTKEYPREFIX("sortkeyprefix", Site.SET_ALL),
	TIMESTAMP("timestamp", Site.SET_ALL),
	TITLE("title", Site.SET_ALL),
	TYPE("type", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryCategorymembersProp> set =
				EnumSet.noneOf(QueryCategorymembersProp.class);

		public QueryCategorymembersProp[] build() {
			return set.toArray(QueryCategorymembersProp[]::new);
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder SORTKEY() {
			set.add(SORTKEY);
			return this;
		}

		public Builder SORTKEYPREFIX() {
			set.add(SORTKEYPREFIX);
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

		public Builder TYPE() {
			set.add(TYPE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryCategorymembersProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
