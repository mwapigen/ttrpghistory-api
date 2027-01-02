package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Which pieces of information to include: */
public enum QueryUsersProp {
	BLOCKINFO("blockinfo", Site.SET_ALL),
	CANCREATE("cancreate", Site.SET_ALL),
	CENTRALIDS("centralids", Site.SET_ALL),
	EDITCOUNT("editcount", Site.SET_ALL),
	EMAILABLE("emailable", Site.SET_ALL),
	GENDER("gender", Site.SET_ALL),
	GROUPMEMBERSHIPS("groupmemberships", Site.SET_ALL),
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
		private EnumSet<QueryUsersProp> set = EnumSet.noneOf(QueryUsersProp.class);

		public QueryUsersProp[] build() {
			return set.toArray(QueryUsersProp[]::new);
		}

		public Builder BLOCKINFO() {
			set.add(BLOCKINFO);
			return this;
		}

		public Builder CANCREATE() {
			set.add(CANCREATE);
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

		public Builder EMAILABLE() {
			set.add(EMAILABLE);
			return this;
		}

		public Builder GENDER() {
			set.add(GENDER);
			return this;
		}

		public Builder GROUPMEMBERSHIPS() {
			set.add(GROUPMEMBERSHIPS);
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

	private QueryUsersProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
