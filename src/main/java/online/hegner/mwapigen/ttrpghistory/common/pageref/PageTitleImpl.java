package online.hegner.mwapigen.ttrpghistory.common.pageref;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.Interwiki;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;

/** Default site-bound implementation of {@link PageTitle}. */
public final class PageTitleImpl implements PageTitle {
	private final Site site;
	private final MWTitle title;

	PageTitleImpl(Site site, MWTitle title) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		if (title == null) {
			throw new NullPointerException("title is marked non-null but is null");
		}
		this.site = site;
		this.title = title;
	}

	/** Creates a site-bound parsed title. */
	public static PageTitleImpl of(Site site, String txt) {
		return new PageTitleImpl(site, MWTitle.of(txt));
	}

	/** Creates a site-bound parsed title. */
	public static PageTitleImpl of(Site site, NS ns, String title) {
		return new PageTitleImpl(site, MWTitle.of(ns, title));
	}

	/** Creates a site-bound parsed title. */
	public static PageTitleImpl of(Site site, MWTitle title) {
		return new PageTitleImpl(site, title);
	}

	/**
	 * Deserializes a site-bound title, injecting the site of the executor that produced the
	 * response.
	 */
	@JsonCreator
	@Nullable
	public static PageTitleImpl fromJson(@JacksonInject Site site, @Nullable JsonNode item) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		var parsed = MWTitle.fromJson(item);
		return parsed == null ? null : new PageTitleImpl(site, parsed);
	}

	/** {@inheritDoc} */
	@Override
	public Site getSite() {
		return site;
	}

	/** {@inheritDoc} */
	@Override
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
	@JsonValue
	public String toFullTitle() {
		return title.toFullTitle();
	}

	/** {@inheritDoc} */
	@Override
	public String toString() {
		return title.toString();
	}

	/** {@inheritDoc} */
	@Override
	public String toWikitextLink(boolean withNamespacePrefix) {
		return title.toWikitextLink(withNamespacePrefix);
	}

	/** {@inheritDoc} */
	@Override
	public PageTitle withoutHash() {
		if (title.getHash() == null) return this;
		return new PageTitleImpl(
				site, MWTitle.of(title.getInterwiki(), title.getNs(), title.getName(), null));
	}

	/** {@inheritDoc} */
	@Override
	public PageTitle withNS(NS ns) {
		return new PageTitleImpl(site, title.withNS(ns));
	}

	/** {@inheritDoc} */
	@Override
	public boolean equals(@Nullable Object obj) {
		if (this == obj) return true;
		if (obj instanceof PageId) return false;
		if (!(obj instanceof PageTitle p)) return false;
		return site == p.getSite() && title.equals(p.getTitle());
	}

	/** {@inheritDoc} */
	@Override
	public int hashCode() {
		return Objects.hash(site, title);
	}
}
