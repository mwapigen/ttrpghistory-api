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
public enum QueryTranscludedinProp {
	PAGEID("pageid", Site.SET_ALL),
	REDIRECT("redirect", Site.SET_ALL),
	TITLE("title", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryTranscludedinProp> set = EnumSet.noneOf(QueryTranscludedinProp.class);

		public QueryTranscludedinProp[] build() {
			return set.toArray(QueryTranscludedinProp[]::new);
		}

		public Builder PAGEID() {
			set.add(PAGEID);
			return this;
		}

		public Builder REDIRECT() {
			set.add(REDIRECT);
			return this;
		}

		public Builder TITLE() {
			set.add(TITLE);
			return this;
		}
	}
}
