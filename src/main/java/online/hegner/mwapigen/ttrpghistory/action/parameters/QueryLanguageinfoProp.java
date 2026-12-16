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

/** Which information to get for each language. */
@Getter
@RequiredArgsConstructor
public enum QueryLanguageinfoProp {
	AUTONYM("autonym", Site.SET_ALL),
	BCP47("bcp47", Site.SET_ALL),
	CODE("code", Site.SET_ALL),
	DIR("dir", Site.SET_ALL),
	FALLBACKS("fallbacks", Site.SET_ALL),
	NAME("name", Site.SET_ALL),
	VARIANTNAMES("variantnames", Site.SET_ALL),
	VARIANTS("variants", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryLanguageinfoProp> set = EnumSet.noneOf(QueryLanguageinfoProp.class);

		public QueryLanguageinfoProp[] build() {
			return set.toArray(QueryLanguageinfoProp[]::new);
		}

		public Builder AUTONYM() {
			set.add(AUTONYM);
			return this;
		}

		public Builder BCP47() {
			set.add(BCP47);
			return this;
		}

		public Builder CODE() {
			set.add(CODE);
			return this;
		}

		public Builder DIR() {
			set.add(DIR);
			return this;
		}

		public Builder FALLBACKS() {
			set.add(FALLBACKS);
			return this;
		}

		public Builder NAME() {
			set.add(NAME);
			return this;
		}

		public Builder VARIANTNAMES() {
			set.add(VARIANTNAMES);
			return this;
		}

		public Builder VARIANTS() {
			set.add(VARIANTS);
			return this;
		}
	}
}
