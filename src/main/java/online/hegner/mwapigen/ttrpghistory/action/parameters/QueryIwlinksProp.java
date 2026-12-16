package online.hegner.mwapigen.ttrpghistory.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/** Which additional properties to get for each interwiki link: */
@Getter
@RequiredArgsConstructor
public enum QueryIwlinksProp {
	URL("url", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryIwlinksProp> set = EnumSet.noneOf(QueryIwlinksProp.class);

		public QueryIwlinksProp[] build() {
			return set.toArray(QueryIwlinksProp[]::new);
		}

		public Builder URL() {
			set.add(URL);
			return this;
		}
	}
}
