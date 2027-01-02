package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/**
 * Override content of the revision specified by <var>totitle</var>, <var>toid</var> or
 * <var>torev</var>.
 *
 * <p>This parameter specifies the slots that are to be modified. Use <var>totext-&#x7B;slot}</var>,
 * <var>tocontentmodel-&#x7B;slot}</var>, and <var>tocontentformat-&#x7B;slot}</var> to specify
 * content for each slot.
 */
public enum CompareToslots {
	MAIN("main", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CompareToslots> set = EnumSet.noneOf(CompareToslots.class);

		public CompareToslots[] build() {
			return set.toArray(CompareToslots[]::new);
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

	private CompareToslots(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
