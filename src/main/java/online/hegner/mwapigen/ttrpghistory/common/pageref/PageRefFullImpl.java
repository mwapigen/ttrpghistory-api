package online.hegner.mwapigen.ttrpghistory.common.pageref;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.Interwiki;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;

/** Default implementation of {@link PageRefFull}. */
@JsonAutoDetect(
		getterVisibility = Visibility.NONE,
		isGetterVisibility = Visibility.NONE,
		fieldVisibility = Visibility.NONE)
public final class PageRefFullImpl implements PageRefFull {
	private final Site site;
	private final int id;
	private final MWTitle title;

	PageRefFullImpl(Site site, int id, MWTitle title) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		this.site = site;
		if (id <= 0) throw new IllegalArgumentException("Invalid page id: " + id);
		this.id = id;
		this.title = title;
	}

	/** Deserializes a full page reference using the injected site. */
	@JsonCreator
	@Nullable
	public static PageRefFullImpl fromJson(
			@JacksonInject Site site,
			@JsonProperty("pageid") @Nullable Integer pageid,
			@JsonProperty("title") @Nullable JsonNode title) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		if (pageid == null
				|| pageid <= 0
				|| title == null
				|| title.isNull()
				|| title.isMissingNode()) return null;
		MWTitle parsedTitle = MWTitle.fromJson(title);
		if (parsedTitle == null || parsedTitle.getName().isBlank()) return null;
		return new PageRefFullImpl(site, pageid, parsedTitle);
	}

	/** {@inheritDoc} */
	@Override
	public Site getSite() {
		return site;
	}

	/** {@inheritDoc} */
	@Override
	@JsonProperty("pageid")
	public int getId() {
		return id;
	}

	/** {@inheritDoc} */
	@Override
	@JsonProperty("title")
	public MWTitle getTitle() {
		return title;
	}

	/** {@inheritDoc} */
	@Override
	@Nullable
	public Interwiki getInterwiki() {
		return title.getInterwiki();
	}

	/** {@inheritDoc} */
	@Override
	public NS getNs() {
		return title.getNs();
	}

	/** {@inheritDoc} */
	@Override
	public String getName() {
		return title.getName();
	}

	/** {@inheritDoc} */
	@Override
	@Nullable
	public String getHash() {
		return title.getHash();
	}

	/** {@inheritDoc} */
	@Override
	public String toFullTitle() {
		return title.toFullTitle();
	}

	/** {@inheritDoc} */
	@Override
	public String toWikitextLink(boolean withNamespacePrefix) {
		return title.toWikitextLink(withNamespacePrefix);
	}

	/** {@inheritDoc} */
	@Override
	public PageTitle withoutHash() {
		return PageRef.of(
				site, MWTitle.of(title.getInterwiki(), title.getNs(), title.getName(), null));
	}

	/** {@inheritDoc} */
	@Override
	public PageTitle withNS(NS ns) {
		return PageRef.of(site, title.withNS(ns));
	}

	/** {@inheritDoc} */
	@Override
	public boolean equals(@Nullable Object obj) {
		if (this == obj) return true;
		if (!(obj instanceof PageId p)) return false;
		return site == p.getSite() && id == p.getId();
	}

	/** {@inheritDoc} */
	@Override
	public int hashCode() {
		return Objects.hash(site, id);
	}

	/** {@inheritDoc} */
	@Override
	public String toString() {
		return title.toString();
	}
}
