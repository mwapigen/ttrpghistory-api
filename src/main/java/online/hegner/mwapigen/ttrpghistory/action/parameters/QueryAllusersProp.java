package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which pieces of information to include: */
public enum QueryAllusersProp {
	BLOCKINFO("blockinfo", Site.SET_ALL),
	CENTRALIDS("centralids", Site.SET_ALL),
	EDITCOUNT("editcount", Site.SET_ALL),
	GROUPS("groups", Site.SET_ALL),
	IMPLICITGROUPS("implicitgroups", Site.SET_ALL),
	REGISTRATION("registration", Site.SET_ALL),
	RIGHTS("rights", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllusersProp> set = EnumSet.noneOf(QueryAllusersProp.class);

		public QueryAllusersProp[] build() {
			return set.toArray(QueryAllusersProp[]::new);
		}

		public Builder BLOCKINFO() {
			set.add(BLOCKINFO);
			return this;
		}

		public Builder CENTRALIDS() {
			set.add(CENTRALIDS);
			return this;
		}

		public Builder EDITCOUNT() {
			set.add(EDITCOUNT);
			return this;
		}

		public Builder GROUPS() {
			set.add(GROUPS);
			return this;
		}

		public Builder IMPLICITGROUPS() {
			set.add(IMPLICITGROUPS);
			return this;
		}

		public Builder REGISTRATION() {
			set.add(REGISTRATION);
			return this;
		}

		public Builder RIGHTS() {
			set.add(RIGHTS);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllusersProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
