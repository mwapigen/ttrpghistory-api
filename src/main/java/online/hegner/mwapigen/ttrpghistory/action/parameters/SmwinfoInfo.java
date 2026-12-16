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

/** The info to provide. */
@Getter
@RequiredArgsConstructor
public enum SmwinfoInfo {
	CONCEPTCOUNT("conceptcount", Site.SET_ALL),
	DECLAREDPROPCOUNT("declaredpropcount", Site.SET_ALL),
	DELETECOUNT("deletecount", Site.SET_ALL),
	ERRORCOUNT("errorcount", Site.SET_ALL),
	FORMATCOUNT("formatcount", Site.SET_ALL),
	JOBCOUNT("jobcount", Site.SET_ALL),
	PROPCOUNT("propcount", Site.SET_ALL),
	PROPPAGECOUNT("proppagecount", Site.SET_ALL),
	QUERYCOUNT("querycount", Site.SET_ALL),
	QUERYSIZE("querysize", Site.SET_ALL),
	SUBOBJECTCOUNT("subobjectcount", Site.SET_ALL),
	TOTALPROPCOUNT("totalpropcount", Site.SET_ALL),
	USEDPROPCOUNT("usedpropcount", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<SmwinfoInfo> set = EnumSet.noneOf(SmwinfoInfo.class);

		public SmwinfoInfo[] build() {
			return set.toArray(SmwinfoInfo[]::new);
		}

		public Builder CONCEPTCOUNT() {
			set.add(CONCEPTCOUNT);
			return this;
		}

		public Builder DECLAREDPROPCOUNT() {
			set.add(DECLAREDPROPCOUNT);
			return this;
		}

		public Builder DELETECOUNT() {
			set.add(DELETECOUNT);
			return this;
		}

		public Builder ERRORCOUNT() {
			set.add(ERRORCOUNT);
			return this;
		}

		public Builder FORMATCOUNT() {
			set.add(FORMATCOUNT);
			return this;
		}

		public Builder JOBCOUNT() {
			set.add(JOBCOUNT);
			return this;
		}

		public Builder PROPCOUNT() {
			set.add(PROPCOUNT);
			return this;
		}

		public Builder PROPPAGECOUNT() {
			set.add(PROPPAGECOUNT);
			return this;
		}

		public Builder QUERYCOUNT() {
			set.add(QUERYCOUNT);
			return this;
		}

		public Builder QUERYSIZE() {
			set.add(QUERYSIZE);
			return this;
		}

		public Builder SUBOBJECTCOUNT() {
			set.add(SUBOBJECTCOUNT);
			return this;
		}

		public Builder TOTALPROPCOUNT() {
			set.add(TOTALPROPCOUNT);
			return this;
		}

		public Builder USEDPROPCOUNT() {
			set.add(USEDPROPCOUNT);
			return this;
		}
	}
}
