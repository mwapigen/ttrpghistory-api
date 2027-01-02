package online.hegner.mwapigen.ttrpghistory.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.jspecify.annotations.Nullable;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;

public enum NS {
	MEDIA(-2, false, "Media:", "Media", null, null),
	SPECIAL(-1, false, "Special:", "Special", null, null),
	MAIN(0, false, "", "Main", null, null),
	TALK(1, true, "Talk:", "Talk", null, null),
	USER(2, false, "User:", "User", null, null),
	USER_TALK(3, true, "User talk:", "User talk", null, null),
	PROJECT(
			4,
			false,
			"Project:",
			"Project",
			Site::getProjectNamespace,
			Site::getProjectNamespacePrefix),
	PROJECT_TALK(
			5,
			true,
			"Project talk:",
			"Project talk",
			Site::getProjectTalkNamespace,
			Site::getProjectTalkNamespacePrefix),
	FILE(6, false, "File:", "File", null, null),
	FILE_TALK(7, true, "File talk:", "File talk", null, null),
	MEDIAWIKI(8, false, "MediaWiki:", "MediaWiki", null, null),
	MEDIAWIKI_TALK(9, true, "MediaWiki talk:", "MediaWiki talk", null, null),
	TEMPLATE(10, false, "Template:", "Template", null, null),
	TEMPLATE_TALK(11, true, "Template talk:", "Template talk", null, null),
	HELP(12, false, "Help:", "Help", null, null),
	HELP_TALK(13, true, "Help talk:", "Help talk", null, null),
	CATEGORY(14, false, "Category:", "Category", null, null),
	CATEGORY_TALK(15, true, "Category talk:", "Category talk", null, null),
	PROPERTY(102, false, "Property:", "Property", null, null),
	PROPERTY_TALK(103, true, "Property talk:", "Property talk", null, null),
	FORM(106, false, "Form:", "Form", null, null),
	FORM_TALK(107, true, "Form talk:", "Form talk", null, null),
	CONCEPT(108, false, "Concept:", "Concept", null, null),
	CONCEPT_TALK(109, true, "Concept talk:", "Concept talk", null, null),
	SMW_SCHEMA(112, false, "smw/schema:", "smw/schema", null, null),
	SMW_SCHEMA_TALK(113, true, "smw/schema talk:", "smw/schema talk", null, null),
	META(126, false, "Meta:", "Meta", null, null),
	META_TALK(127, true, "Meta talk:", "Meta talk", null, null),
	FACTS(128, false, "Facts:", "Facts", null, null),
	FACTS_TALK(129, true, "Facts talk:", "Facts talk", null, null),
	STYLE(130, false, "Style:", "Style", null, null),
	STYLE_TALK(131, true, "Style talk:", "Style talk", null, null),
	WIDGET(274, false, "Widget:", "Widget", null, null),
	WIDGET_TALK(275, true, "Widget talk:", "Widget talk", null, null),
	GEOJSON(420, false, "GeoJson:", "GeoJson", null, null),
	GEOJSON_TALK(421, true, "GeoJson talk:", "GeoJson talk", null, null);
	private static final Map<String, NS> BY_NAME = new HashMap<>();

	static {
		for (var ns : values()) BY_NAME.putIfAbsent(ns.label.toLowerCase(Locale.ROOT), ns);
		for (var ns : values()) {
			if (ns.alternativeLabels == null) continue;
			for (var site : Site.values()) {
				var alt = ns.alternativeLabels.apply(site);
				if (alt != null) BY_NAME.putIfAbsent(alt.toLowerCase(Locale.ROOT), ns);
			}
		}
		BY_NAME.putIfAbsent("project", fromId(4));
		BY_NAME.putIfAbsent("project talk", fromId(5));
	}

	private final int id;
	private final boolean talk;
	private final String prefix;
	private final String label;
	@Nullable private final Function<Site, String> alternativeLabels;
	@Nullable private final Function<Site, String> alternativePrefixes;

	@JsonValue
	public int getJsonValue() {
		return id;
	}

	@JsonCreator
	@Nullable
	public static NS fromJson(int id) {
		try {
			return fromId(id);
		} catch (IllegalArgumentException e) {
			// pages with invalid titles may carry a namespace this client does
			// not know; keep the rest of the response usable
			return null;
		}
	}

	public static NS fromId(int id) {
		return switch (id) {
			case -2 -> MEDIA;
			case -1 -> SPECIAL;
			case 0 -> MAIN;
			case 1 -> TALK;
			case 2 -> USER;
			case 3 -> USER_TALK;
			case 4 -> PROJECT;
			case 5 -> PROJECT_TALK;
			case 6 -> FILE;
			case 7 -> FILE_TALK;
			case 8 -> MEDIAWIKI;
			case 9 -> MEDIAWIKI_TALK;
			case 10 -> TEMPLATE;
			case 11 -> TEMPLATE_TALK;
			case 12 -> HELP;
			case 13 -> HELP_TALK;
			case 14 -> CATEGORY;
			case 15 -> CATEGORY_TALK;
			case 102 -> PROPERTY;
			case 103 -> PROPERTY_TALK;
			case 106 -> FORM;
			case 107 -> FORM_TALK;
			case 108 -> CONCEPT;
			case 109 -> CONCEPT_TALK;
			case 112 -> SMW_SCHEMA;
			case 113 -> SMW_SCHEMA_TALK;
			case 126 -> META;
			case 127 -> META_TALK;
			case 128 -> FACTS;
			case 129 -> FACTS_TALK;
			case 130 -> STYLE;
			case 131 -> STYLE_TALK;
			case 274 -> WIDGET;
			case 275 -> WIDGET_TALK;
			case 420 -> GEOJSON;
			case 421 -> GEOJSON_TALK;
			default -> throw new IllegalArgumentException("Unknown namespace id " + id);
		};
	}

	public static NS fromName(String name) {
		NS result = fromNameOrNull(name);
		if (result == null) {
			throw new IllegalArgumentException("Unknown namespace name " + name);
		}
		return result;
	}

	@Nullable
	public static NS fromNameOrNull(String name) {
		if (name == null) return null;
		return BY_NAME.get(name.strip().toLowerCase(Locale.ROOT));
	}

	public int getId() {
		return this.id;
	}

	public boolean isTalk() {
		return this.talk;
	}

	public String getPrefix() {
		return this.prefix;
	}

	public String getLabel() {
		return this.label;
	}

	@Nullable
	public Function<Site, String> getAlternativeLabels() {
		return this.alternativeLabels;
	}

	@Nullable
	public Function<Site, String> getAlternativePrefixes() {
		return this.alternativePrefixes;
	}

	private NS(
			int id,
			boolean talk,
			String prefix,
			String label,
			@Nullable Function<Site, String> alternativeLabels,
			@Nullable Function<Site, String> alternativePrefixes) {
		this.id = id;
		this.talk = talk;
		this.prefix = prefix;
		this.label = label;
		this.alternativeLabels = alternativeLabels;
		this.alternativePrefixes = alternativePrefixes;
	}
}
