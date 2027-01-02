package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/**
 * Override content of the revision specified by <var>fromtitle</var>, <var>fromid</var> or
 * <var>fromrev</var>.
 *
 * <p>This parameter specifies the slots that are to be modified. Use
 * <var>fromtext-&#x7B;slot}</var>, <var>fromcontentmodel-&#x7B;slot}</var>, and
 * <var>fromcontentformat-&#x7B;slot}</var> to specify content for each slot.
 */
public enum CompareFromslots {
	MAIN("main", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CompareFromslots> set = EnumSet.noneOf(CompareFromslots.class);

		public CompareFromslots[] build() {
			return set.toArray(CompareFromslots[]::new);
		}

		public Builder MAIN() {
			set.add(MAIN);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private CompareFromslots(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
