package online.hegner.mwapigen.ttrpghistory.common.pageref;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonAutoDetect;
import com.fasterxml.jackson.annotation.JsonAutoDetect.Visibility;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.Site;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;

/** Default site-bound implementation of {@link PageId}. */
@JsonAutoDetect(
		getterVisibility = Visibility.NONE,
		isGetterVisibility = Visibility.NONE,
		fieldVisibility = Visibility.NONE)
public final class PageIdImpl implements PageId {
	private final Site site;
	private final int id;

	PageIdImpl(Site site, int id) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		this.site = site;
		if (id <= 0) throw new IllegalArgumentException("Invalid page id: " + id);
		this.id = id;
	}

	/** Deserializes a site-bound page id using the injected site. */
	@JsonCreator(mode = JsonCreator.Mode.DELEGATING)
	@Nullable
	public static PageIdImpl fromJson(@JacksonInject Site site, @Nullable JsonNode node) {
		if (site == null) {
			throw new NullPointerException("site is marked non-null but is null");
		}
		if (node == null || node.isNull() || node.isMissingNode()) return null;
		int id;
		if (node.isNumber()) {
			id = node.intValue();
		} else if (node.isString()) {
			var text = node.stringValue().strip();
			if (text.isEmpty()) return null;
			try {
				id = Integer.parseInt(text);
			} catch (NumberFormatException e) {
				return null;
			}
		} else if (node.isObject()) {
			JsonNode idNode =
					node.has("pageid")
							? node.get("pageid")
							: node.has("pageId") ? node.get("pageId") : node.get("id");
			if (idNode == null || idNode.isNull()) return null;
			if (idNode.isNumber()) id = idNode.intValue();
			else if (idNode.isString()) {
				try {
					id = Integer.parseInt(idNode.stringValue().strip());
				} catch (NumberFormatException e) {
					return null;
				}
			} else return null;
		} else return null;
		if (id <= 0) return null;
		return new PageIdImpl(site, id);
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
		return "@" + site + ":" + id;
	}
}
