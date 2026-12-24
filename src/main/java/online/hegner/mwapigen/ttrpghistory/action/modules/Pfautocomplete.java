package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.UserGroup;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/** Autocompletion used by the Page Forms extension. */
public class Pfautocomplete implements Module<ApiResponse>, MainActionModule<ApiResponse> {
	public static Pfautocomplete create() {
		return new Pfautocomplete();
	}

	private Pfautocomplete() {}

	private @Nullable String base_cargo_field;
	private @Nullable String base_cargo_table;
	private @Nullable String baseprop;
	private @Nullable String basevalue;
	private @Nullable String cargo_field;
	private @Nullable String cargo_table;
	private @Nullable String cargo_where;
	private @Nullable String category;
	private @Nullable String concept;
	private @Nullable String external_url;
	private @Nullable Integer limit;
	private @Nullable String mappingcargofield;
	private @Nullable String mappingcargotable;
	private @Nullable String mappingproperty;
	private @Nullable String mappingtemplate;
	private @Nullable String namespace;
	private @Nullable String property;
	private @Nullable String semantic_query;
	private @Nullable String substr;
	private @Nullable String wikidata;

	/** The Cargo field for a previous field in the form to check against */
	public Pfautocomplete base_cargo_field(String base_cargo_field) {
		this.base_cargo_field = base_cargo_field;
		return this;
	}

	/** The Cargo field for a previous field in the form to check against */
	public @Nullable String getBase_cargo_field() {
		return this.base_cargo_field;
	}

	/** The Cargo table for a previous field in the form to check against */
	public Pfautocomplete base_cargo_table(String base_cargo_table) {
		this.base_cargo_table = base_cargo_table;
		return this;
	}

	/** The Cargo table for a previous field in the form to check against */
	public @Nullable String getBase_cargo_table() {
		return this.base_cargo_table;
	}

	/** A previous Semantic MediaWiki property in the form to check against */
	public Pfautocomplete baseprop(String baseprop) {
		this.baseprop = baseprop;
		return this;
	}

	/** A previous Semantic MediaWiki property in the form to check against */
	public @Nullable String getBaseprop() {
		return this.baseprop;
	}

	/** The value to check for the previous property or field */
	public Pfautocomplete basevalue(String basevalue) {
		this.basevalue = basevalue;
		return this;
	}

	/** The value to check for the previous property or field */
	public @Nullable String getBasevalue() {
		return this.basevalue;
	}

	/** The field of the Cargo table whose values will be autocompleted on */
	public Pfautocomplete cargo_field(String cargo_field) {
		this.cargo_field = cargo_field;
		return this;
	}

	/** The field of the Cargo table whose values will be autocompleted on */
	public @Nullable String getCargo_field() {
		return this.cargo_field;
	}

	/** A database table, defined by the Cargo extension, whose values will be autocompleted on */
	public Pfautocomplete cargo_table(String cargo_table) {
		this.cargo_table = cargo_table;
		return this;
	}

	/** A database table, defined by the Cargo extension, whose values will be autocompleted on */
	public @Nullable String getCargo_table() {
		return this.cargo_table;
	}

	/** A filter to apply, if the cargo_table and cargo_field parameters are set */
	public Pfautocomplete cargo_where(String cargo_where) {
		this.cargo_where = cargo_where;
		return this;
	}

	/** A filter to apply, if the cargo_table and cargo_field parameters are set */
	public @Nullable String getCargo_where() {
		return this.cargo_where;
	}

	/** A category whose pages will be autocompleted on */
	public Pfautocomplete category(String category) {
		this.category = category;
		return this;
	}

	/** A category whose pages will be autocompleted on */
	public @Nullable String getCategory() {
		return this.category;
	}

	/** A Semantic MediaWiki "concept" whose pages will be autocompleted on */
	public Pfautocomplete concept(String concept) {
		this.concept = concept;
		return this;
	}

	/** A Semantic MediaWiki "concept" whose pages will be autocompleted on */
	public @Nullable String getConcept() {
		return this.concept;
	}

	/** An alias for an external URL from which to get values */
	public Pfautocomplete external_url(String external_url) {
		this.external_url = external_url;
		return this;
	}

	/** An alias for an external URL from which to get values */
	public @Nullable String getExternal_url() {
		return this.external_url;
	}

	/** A limit on the number of results returned */
	public Pfautocomplete limit(Integer limit) {
		this.limit = limit;
		return this;
	}

	/** A limit on the number of results returned */
	public @Nullable Integer getLimit() {
		return this.limit;
	}

	/** A Cargo field used to map values to labels */
	public Pfautocomplete mappingcargofield(String mappingcargofield) {
		this.mappingcargofield = mappingcargofield;
		return this;
	}

	/** A Cargo field used to map values to labels */
	public @Nullable String getMappingcargofield() {
		return this.mappingcargofield;
	}

	/** A Cargo table used to map values to labels */
	public Pfautocomplete mappingcargotable(String mappingcargotable) {
		this.mappingcargotable = mappingcargotable;
		return this;
	}

	/** A Cargo table used to map values to labels */
	public @Nullable String getMappingcargotable() {
		return this.mappingcargotable;
	}

	/** A Semantic MediaWiki property used to map values to labels */
	public Pfautocomplete mappingproperty(String mappingproperty) {
		this.mappingproperty = mappingproperty;
		return this;
	}

	/** A Semantic MediaWiki property used to map values to labels */
	public @Nullable String getMappingproperty() {
		return this.mappingproperty;
	}

	/** A template used to map values to labels */
	public Pfautocomplete mappingtemplate(String mappingtemplate) {
		this.mappingtemplate = mappingtemplate;
		return this;
	}

	/** A template used to map values to labels */
	public @Nullable String getMappingtemplate() {
		return this.mappingtemplate;
	}

	/** A namespace whose pages will be autocompleted on */
	public Pfautocomplete namespace(String namespace) {
		this.namespace = namespace;
		return this;
	}

	/** A namespace whose pages will be autocompleted on */
	public @Nullable String getNamespace() {
		return this.namespace;
	}

	/** A Semantic MediaWiki property whose values will be autocompleted on */
	public Pfautocomplete property(String property) {
		this.property = property;
		return this;
	}

	/** A Semantic MediaWiki property whose values will be autocompleted on */
	public @Nullable String getProperty() {
		return this.property;
	}

	/** A Semantic MediaWiki query whose results will be autocompleted on */
	public Pfautocomplete semantic_query(String semantic_query) {
		this.semantic_query = semantic_query;
		return this;
	}

	/** A Semantic MediaWiki query whose results will be autocompleted on */
	public @Nullable String getSemantic_query() {
		return this.semantic_query;
	}

	/** The substring to autocomplete on */
	public Pfautocomplete substr(String substr) {
		this.substr = substr;
		return this;
	}

	/** The substring to autocomplete on */
	public @Nullable String getSubstr() {
		return this.substr;
	}

	/** Search string for getting values from Wikidata */
	public Pfautocomplete wikidata(String wikidata) {
		this.wikidata = wikidata;
		return this;
	}

	/** Search string for getting values from Wikidata */
	public @Nullable String getWikidata() {
		return this.wikidata;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Pfautocomplete(");
		{
			var __value_base_cargo_field = base_cargo_field;
			if (__value_base_cargo_field != null) {
				sb.append("base_cargo_field").append("=").append(__value_base_cargo_field);
				sb.append(", ");
			}
		}
		{
			var __value_base_cargo_table = base_cargo_table;
			if (__value_base_cargo_table != null) {
				sb.append("base_cargo_table").append("=").append(__value_base_cargo_table);
				sb.append(", ");
			}
		}
		{
			var __value_baseprop = baseprop;
			if (__value_baseprop != null) {
				sb.append("baseprop").append("=").append(__value_baseprop);
				sb.append(", ");
			}
		}
		{
			var __value_basevalue = basevalue;
			if (__value_basevalue != null) {
				sb.append("basevalue").append("=").append(__value_basevalue);
				sb.append(", ");
			}
		}
		{
			var __value_cargo_field = cargo_field;
			if (__value_cargo_field != null) {
				sb.append("cargo_field").append("=").append(__value_cargo_field);
				sb.append(", ");
			}
		}
		{
			var __value_cargo_table = cargo_table;
			if (__value_cargo_table != null) {
				sb.append("cargo_table").append("=").append(__value_cargo_table);
				sb.append(", ");
			}
		}
		{
			var __value_cargo_where = cargo_where;
			if (__value_cargo_where != null) {
				sb.append("cargo_where").append("=").append(__value_cargo_where);
				sb.append(", ");
			}
		}
		{
			var __value_category = category;
			if (__value_category != null) {
				sb.append("category").append("=").append(__value_category);
				sb.append(", ");
			}
		}
		{
			var __value_concept = concept;
			if (__value_concept != null) {
				sb.append("concept").append("=").append(__value_concept);
				sb.append(", ");
			}
		}
		{
			var __value_external_url = external_url;
			if (__value_external_url != null) {
				sb.append("external_url").append("=").append(__value_external_url);
				sb.append(", ");
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				sb.append("limit").append("=").append(__value_limit.toString());
				sb.append(", ");
			}
		}
		{
			var __value_mappingcargofield = mappingcargofield;
			if (__value_mappingcargofield != null) {
				sb.append("mappingcargofield").append("=").append(__value_mappingcargofield);
				sb.append(", ");
			}
		}
		{
			var __value_mappingcargotable = mappingcargotable;
			if (__value_mappingcargotable != null) {
				sb.append("mappingcargotable").append("=").append(__value_mappingcargotable);
				sb.append(", ");
			}
		}
		{
			var __value_mappingproperty = mappingproperty;
			if (__value_mappingproperty != null) {
				sb.append("mappingproperty").append("=").append(__value_mappingproperty);
				sb.append(", ");
			}
		}
		{
			var __value_mappingtemplate = mappingtemplate;
			if (__value_mappingtemplate != null) {
				sb.append("mappingtemplate").append("=").append(__value_mappingtemplate);
				sb.append(", ");
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				sb.append("namespace").append("=").append(__value_namespace);
				sb.append(", ");
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				sb.append("property").append("=").append(__value_property);
				sb.append(", ");
			}
		}
		{
			var __value_semantic_query = semantic_query;
			if (__value_semantic_query != null) {
				sb.append("semantic_query").append("=").append(__value_semantic_query);
				sb.append(", ");
			}
		}
		{
			var __value_substr = substr;
			if (__value_substr != null) {
				sb.append("substr").append("=").append(__value_substr);
				sb.append(", ");
			}
		}
		{
			var __value_wikidata = wikidata;
			if (__value_wikidata != null) {
				sb.append("wikidata").append("=").append(__value_wikidata);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_base_cargo_field = base_cargo_field;
			if (__value_base_cargo_field != null) {
				ctx.addParameter("base_cargo_field", __value_base_cargo_field);
			}
		}
		{
			var __value_base_cargo_table = base_cargo_table;
			if (__value_base_cargo_table != null) {
				ctx.addParameter("base_cargo_table", __value_base_cargo_table);
			}
		}
		{
			var __value_baseprop = baseprop;
			if (__value_baseprop != null) {
				ctx.addParameter("baseprop", __value_baseprop);
			}
		}
		{
			var __value_basevalue = basevalue;
			if (__value_basevalue != null) {
				ctx.addParameter("basevalue", __value_basevalue);
			}
		}
		{
			var __value_cargo_field = cargo_field;
			if (__value_cargo_field != null) {
				ctx.addParameter("cargo_field", __value_cargo_field);
			}
		}
		{
			var __value_cargo_table = cargo_table;
			if (__value_cargo_table != null) {
				ctx.addParameter("cargo_table", __value_cargo_table);
			}
		}
		{
			var __value_cargo_where = cargo_where;
			if (__value_cargo_where != null) {
				ctx.addParameter("cargo_where", __value_cargo_where);
			}
		}
		{
			var __value_category = category;
			if (__value_category != null) {
				ctx.addParameter("category", __value_category);
			}
		}
		{
			var __value_concept = concept;
			if (__value_concept != null) {
				ctx.addParameter("concept", __value_concept);
			}
		}
		{
			var __value_external_url = external_url;
			if (__value_external_url != null) {
				ctx.addParameter("external_url", __value_external_url);
			}
		}
		{
			var __value_limit = limit;
			if (__value_limit != null) {
				ctx.addParameter("limit", __value_limit.toString());
			}
		}
		{
			var __value_mappingcargofield = mappingcargofield;
			if (__value_mappingcargofield != null) {
				ctx.addParameter("mappingcargofield", __value_mappingcargofield);
			}
		}
		{
			var __value_mappingcargotable = mappingcargotable;
			if (__value_mappingcargotable != null) {
				ctx.addParameter("mappingcargotable", __value_mappingcargotable);
			}
		}
		{
			var __value_mappingproperty = mappingproperty;
			if (__value_mappingproperty != null) {
				ctx.addParameter("mappingproperty", __value_mappingproperty);
			}
		}
		{
			var __value_mappingtemplate = mappingtemplate;
			if (__value_mappingtemplate != null) {
				ctx.addParameter("mappingtemplate", __value_mappingtemplate);
			}
		}
		{
			var __value_namespace = namespace;
			if (__value_namespace != null) {
				ctx.addParameter("namespace", __value_namespace);
			}
		}
		{
			var __value_property = property;
			if (__value_property != null) {
				ctx.addParameter("property", __value_property);
			}
		}
		{
			var __value_semantic_query = semantic_query;
			if (__value_semantic_query != null) {
				ctx.addParameter("semantic_query", __value_semantic_query);
			}
		}
		{
			var __value_substr = substr;
			if (__value_substr != null) {
				ctx.addParameter("substr", __value_substr);
			}
		}
		{
			var __value_wikidata = wikidata;
			if (__value_wikidata != null) {
				ctx.addParameter("wikidata", __value_wikidata);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Pfautocomplete.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Pfautocomplete.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
