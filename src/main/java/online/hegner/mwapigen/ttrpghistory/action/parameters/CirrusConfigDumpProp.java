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

/** Type of configuration variables to dump */
@Getter
@RequiredArgsConstructor
public enum CirrusConfigDumpProp {
	GLOBALS("globals", Site.SET_ALL),
	NAMESPACEMAP("namespacemap", Site.SET_ALL),
	PROFILES("profiles", Site.SET_ALL),
	REPLICAGROUP("replicagroup", Site.SET_ALL),
	USERTESTING("usertesting", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<CirrusConfigDumpProp> set = EnumSet.noneOf(CirrusConfigDumpProp.class);

		public CirrusConfigDumpProp[] build() {
			return set.toArray(CirrusConfigDumpProp[]::new);
		}

		public Builder GLOBALS() {
			set.add(GLOBALS);
			return this;
		}

		public Builder NAMESPACEMAP() {
			set.add(NAMESPACEMAP);
			return this;
		}

		public Builder PROFILES() {
			set.add(PROFILES);
			return this;
		}

		public Builder REPLICAGROUP() {
			set.add(REPLICAGROUP);
			return this;
		}

		public Builder USERTESTING() {
			set.add(USERTESTING);
			return this;
		}
	}
}
