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

/**
 * Only list these page properties
 * (<kbd>[[Special:ApiHelp/query+pagepropnames|action=query&list=pagepropnames]]</kbd> returns page
 * property names in use). Useful for checking whether pages use a certain page property.
 */
@Getter
@RequiredArgsConstructor
public enum QueryPagepropsProp {
	PFDEFAULTFORM("PFDefaultForm", Site.SET_ALL),
	PAGEFORMSTEMPLATEPARAMS("PageFormsTemplateParams", Site.SET_ALL),
	DEFAULTSORT("defaultsort", Site.SET_ALL),
	DISPLAYTITLE("displaytitle", Site.SET_ALL),
	EXPECTUNUSEDCATEGORY("expectunusedcategory", Site.SET_ALL),
	HIDDENCAT("hiddencat", Site.SET_ALL),
	NEWSECTIONLINK("newsectionlink", Site.SET_ALL),
	NOEDITSECTION("noeditsection", Site.SET_ALL),
	/** supported by: PF */
	NOINDEX("noindex", java.util.EnumSet.of(Site.PF)),
	NOTOC("notoc", Site.SET_ALL),
	PAGE_IMAGE_FREE("page_image_free", Site.SET_ALL),
	TEMPLATEDATA("templatedata", Site.SET_ALL),
	TOC("toc", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public static Builder builder() {
		return new Builder();
	}

	public static class Builder {
		private EnumSet<QueryPagepropsProp> set = EnumSet.noneOf(QueryPagepropsProp.class);

		public QueryPagepropsProp[] build() {
			return set.toArray(QueryPagepropsProp[]::new);
		}

		public Builder PFDEFAULTFORM() {
			set.add(PFDEFAULTFORM);
			return this;
		}

		public Builder PAGEFORMSTEMPLATEPARAMS() {
			set.add(PAGEFORMSTEMPLATEPARAMS);
			return this;
		}

		public Builder DEFAULTSORT() {
			set.add(DEFAULTSORT);
			return this;
		}

		public Builder DISPLAYTITLE() {
			set.add(DISPLAYTITLE);
			return this;
		}

		public Builder EXPECTUNUSEDCATEGORY() {
			set.add(EXPECTUNUSEDCATEGORY);
			return this;
		}

		public Builder HIDDENCAT() {
			set.add(HIDDENCAT);
			return this;
		}

		public Builder NEWSECTIONLINK() {
			set.add(NEWSECTIONLINK);
			return this;
		}

		public Builder NOEDITSECTION() {
			set.add(NOEDITSECTION);
			return this;
		}

		/** supported by: PF */
		public Builder NOINDEX() {
			set.add(NOINDEX);
			return this;
		}

		public Builder NOTOC() {
			set.add(NOTOC);
			return this;
		}

		public Builder PAGE_IMAGE_FREE() {
			set.add(PAGE_IMAGE_FREE);
			return this;
		}

		public Builder TEMPLATEDATA() {
			set.add(TEMPLATEDATA);
			return this;
		}

		public Builder TOC() {
			set.add(TOC);
			return this;
		}
	}
}
