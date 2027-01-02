package online.hegner.mwapigen.ttrpghistory.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.Site;

public enum Interwiki {
	PFW("pfw", "https://pathfinderwiki.com/wiki/$1", Site.PF),
	SFW("sfw", "https://starfinderwiki.com/wiki/$1", Site.SF),
	WIKIPEDIA("wikipedia", "https://en.wikipedia.org/wiki/$1", null);
	private final String prefix;
	private final String url;
	@Nullable private final Site site;

	@JsonValue
	public String getJsonValue() {
		return prefix;
	}

	@JsonCreator
	public static Interwiki fromJson(String prefix) {
		return fromPrefix(prefix);
	}

	public static Interwiki fromPrefix(String prefix) {
		var res = fromPrefixOrNull(prefix);
		if (res == null) throw new IllegalArgumentException("Unknown interwiki prefix " + prefix);
		return res;
	}

	@Nullable
	public static Interwiki fromPrefixOrNull(String prefix) {
		if (prefix == null) return null;
		var key = prefix.strip();
		for (var iw : values()) if (iw.prefix.equalsIgnoreCase(key)) return iw;
		return null;
	}

	public String getPrefix() {
		return this.prefix;
	}

	public String getUrl() {
		return this.url;
	}

	@Nullable
	public Site getSite() {
		return this.site;
	}

	private Interwiki(String prefix, String url, @Nullable Site site) {
		this.prefix = prefix;
		this.url = url;
		this.site = site;
	}
}
