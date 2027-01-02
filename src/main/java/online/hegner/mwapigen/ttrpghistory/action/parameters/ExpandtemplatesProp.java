package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;
import java.util.EnumSet;

/**
 * Which pieces of information to get.
 *
 * <p>Note that if no values are selected, the result will contain the wikitext, but the output will
 * be in a deprecated format.
 */
public enum ExpandtemplatesProp {
	CATEGORIES("categories", Site.SET_ALL),
	ENCODEDJSCONFIGVARS("encodedjsconfigvars", Site.SET_ALL),
	JSCONFIGVARS("jsconfigvars", Site.SET_ALL),
	MODULES("modules", Site.SET_ALL),
	PARSETREE("parsetree", Site.SET_ALL),
	PROPERTIES("properties", Site.SET_ALL),
	TTL("ttl", Site.SET_ALL),
	VOLATILE("volatile", Site.SET_ALL),
	WIKITEXT("wikitext", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<ExpandtemplatesProp> set = EnumSet.noneOf(ExpandtemplatesProp.class);

		public ExpandtemplatesProp[] build() {
			return set.toArray(ExpandtemplatesProp[]::new);
		}

		public Builder CATEGORIES() {
			set.add(CATEGORIES);
			return this;
		}

		public Builder ENCODEDJSCONFIGVARS() {
			set.add(ENCODEDJSCONFIGVARS);
			return this;
		}

		public Builder JSCONFIGVARS() {
			set.add(JSCONFIGVARS);
			return this;
		}

		public Builder MODULES() {
			set.add(MODULES);
			return this;
		}

		public Builder PARSETREE() {
			set.add(PARSETREE);
			return this;
		}

		public Builder PROPERTIES() {
			set.add(PROPERTIES);
			return this;
		}

		public Builder TTL() {
			set.add(TTL);
			return this;
		}

		public Builder VOLATILE() {
			set.add(VOLATILE);
			return this;
		}

		public Builder WIKITEXT() {
			set.add(WIKITEXT);
			return this;
		}
	}

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private ExpandtemplatesProp(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
