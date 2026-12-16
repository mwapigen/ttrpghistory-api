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

/** What gadget category information to get: */
@Getter
@RequiredArgsConstructor
public enum QueryGadgetcategoriesProp {
	MEMBERS("members", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryGadgetcategoriesProp> set =
				EnumSet.noneOf(QueryGadgetcategoriesProp.class);

		public QueryGadgetcategoriesProp[] build() {
			return set.toArray(QueryGadgetcategoriesProp[]::new);
		}

		public Builder MEMBERS() {
			set.add(MEMBERS);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}
}
