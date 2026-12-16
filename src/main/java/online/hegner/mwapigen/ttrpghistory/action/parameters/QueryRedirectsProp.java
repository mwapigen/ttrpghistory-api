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

/** Which properties to get: */
@Getter
@RequiredArgsConstructor
public enum QueryRedirectsProp {
	FRAGMENT("fragment", Site.SET_ALL),
	PAGEID("pageid", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryRedirectsProp> set = EnumSet.noneOf(QueryRedirectsProp.class);

		public QueryRedirectsProp[] build() {
			return set.toArray(QueryRedirectsProp[]::new);
		}

		public Builder FRAGMENT() {
			set.add(FRAGMENT);
			return this;
		}

		public Builder PAGEID() {
			set.add(PAGEID);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}
}
