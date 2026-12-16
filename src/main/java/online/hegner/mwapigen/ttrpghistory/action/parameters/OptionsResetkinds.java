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

/** List of types of options to reset when the <var>reset</var> option is set. */
@Getter
@RequiredArgsConstructor
public enum OptionsResetkinds {
	ALL("all", Site.SET_ALL),
	REGISTERED("registered", Site.SET_ALL),
	REGISTERED_CHECKMATRIX("registered-checkmatrix", Site.SET_ALL),
	REGISTERED_MULTISELECT("registered-multiselect", Site.SET_ALL),
	SPECIAL("special", Site.SET_ALL),
	UNUSED("unused", Site.SET_ALL),
	USERJS("userjs", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<OptionsResetkinds> set = EnumSet.noneOf(OptionsResetkinds.class);

		public OptionsResetkinds[] build() {
			return set.toArray(OptionsResetkinds[]::new);
		}

		public Builder ALL() {
			set.add(ALL);
			return this;
		}

		public Builder REGISTERED() {
			set.add(REGISTERED);
			return this;
		}

		public Builder REGISTERED_CHECKMATRIX() {
			set.add(REGISTERED_CHECKMATRIX);
			return this;
		}

		public Builder REGISTERED_MULTISELECT() {
			set.add(REGISTERED_MULTISELECT);
			return this;
		}

		public Builder SPECIAL() {
			set.add(SPECIAL);
			return this;
		}

		public Builder UNUSED() {
			set.add(UNUSED);
			return this;
		}

		public Builder USERJS() {
			set.add(USERJS);
			return this;
		}
	}
}
