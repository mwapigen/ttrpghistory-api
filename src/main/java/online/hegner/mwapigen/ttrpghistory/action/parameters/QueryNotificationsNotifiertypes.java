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

/** Notifier types for which to return notifications. */
@Getter
@RequiredArgsConstructor
public enum QueryNotificationsNotifiertypes {
	EMAIL("email", Site.SET_ALL),
	WEB("web", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryNotificationsNotifiertypes> set =
				EnumSet.noneOf(QueryNotificationsNotifiertypes.class);

		public QueryNotificationsNotifiertypes[] build() {
			return set.toArray(QueryNotificationsNotifiertypes[]::new);
		}

		public Builder EMAIL() {
			set.add(EMAIL);
			return this;
		}

		public Builder WEB() {
			set.add(WEB);
			return this;
		}
	}
}
