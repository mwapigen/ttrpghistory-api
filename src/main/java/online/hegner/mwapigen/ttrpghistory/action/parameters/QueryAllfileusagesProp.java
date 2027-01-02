package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which pieces of information to include: */
public enum QueryAllfileusagesProp {
	IDS("ids", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllfileusagesProp> set = EnumSet.noneOf(QueryAllfileusagesProp.class);

		public QueryAllfileusagesProp[] build() {
			return set.toArray(QueryAllfileusagesProp[]::new);
		}

		public Builder IDS() {
			set.add(IDS);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllfileusagesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
