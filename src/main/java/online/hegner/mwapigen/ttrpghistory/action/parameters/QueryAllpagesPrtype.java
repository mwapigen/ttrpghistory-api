package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/** Limit to protected pages only. */
public enum QueryAllpagesPrtype {
	EDIT("edit", Site.SET_ALL),
	MOVE("move", Site.SET_ALL),
	UPLOAD("upload", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryAllpagesPrtype> set = EnumSet.noneOf(QueryAllpagesPrtype.class);

		public QueryAllpagesPrtype[] build() {
			return set.toArray(QueryAllpagesPrtype[]::new);
		}

		public Builder EDIT() {
			set.add(EDIT);
			return this;
		}

		public Builder MOVE() {
			set.add(MOVE);
			return this;
		}

		public Builder UPLOAD() {
			set.add(UPLOAD);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private QueryAllpagesPrtype(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
