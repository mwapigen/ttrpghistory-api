package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagesItem extends AnyJson {
	/** Short summary of the page topic or null if no summary exists. */
	private String description;

	/** Excerpt of the page content matching the search query */
	private String excerpt;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** The title of a page redirection from, if applicable, or null */
	@JsonProperty("matched_title")
	private PageTitle matchedTitle;

	/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
	private PagesItemThumbnail thumbnail;

	/** Page title in reading-friendly format */
	private PageTitle title;

	/** Short summary of the page topic or null if no summary exists. */
	public String getDescription() {
		return this.description;
	}

	/** Excerpt of the page content matching the search query */
	public String getExcerpt() {
		return this.excerpt;
	}

	/** Page identifier */
	public PageId getId() {
		return this.id;
	}

	/** Page title in URL-friendly format */
	public PageTitle getKey() {
		return this.key;
	}

	/** The title of a page redirection from, if applicable, or null */
	public PageTitle getMatchedTitle() {
		return this.matchedTitle;
	}

	/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
	public PagesItemThumbnail getThumbnail() {
		return this.thumbnail;
	}

	/** Page title in reading-friendly format */
	public PageTitle getTitle() {
		return this.title;
	}

	/** Short summary of the page topic or null if no summary exists. */
	public void setDescription(String description) {
		this.description = description;
	}

	/** Excerpt of the page content matching the search query */
	public void setExcerpt(String excerpt) {
		this.excerpt = excerpt;
	}

	/** Page identifier */
	public void setId(PageId id) {
		this.id = id;
	}

	/** Page title in URL-friendly format */
	public void setKey(PageTitle key) {
		this.key = key;
	}

	/** The title of a page redirection from, if applicable, or null */
	public void setMatchedTitle(PageTitle matchedTitle) {
		this.matchedTitle = matchedTitle;
	}

	/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
	public void setThumbnail(PagesItemThumbnail thumbnail) {
		this.thumbnail = thumbnail;
	}

	/** Page title in reading-friendly format */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PagesItem)) return false;
		PagesItem other = (PagesItem) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$description = this.getDescription();
		Object other$description = other.getDescription();
		if (this$description == null
				? other$description != null
				: !this$description.equals(other$description)) return false;
		Object this$excerpt = this.getExcerpt();
		Object other$excerpt = other.getExcerpt();
		if (this$excerpt == null ? other$excerpt != null : !this$excerpt.equals(other$excerpt))
			return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$key = this.getKey();
		Object other$key = other.getKey();
		if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
		Object this$matchedTitle = this.getMatchedTitle();
		Object other$matchedTitle = other.getMatchedTitle();
		if (this$matchedTitle == null
				? other$matchedTitle != null
				: !this$matchedTitle.equals(other$matchedTitle)) return false;
		Object this$thumbnail = this.getThumbnail();
		Object other$thumbnail = other.getThumbnail();
		if (this$thumbnail == null
				? other$thumbnail != null
				: !this$thumbnail.equals(other$thumbnail)) return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PagesItem;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $description = this.getDescription();
		result = result * PRIME + ($description == null ? 43 : $description.hashCode());
		Object $excerpt = this.getExcerpt();
		result = result * PRIME + ($excerpt == null ? 43 : $excerpt.hashCode());
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $matchedTitle = this.getMatchedTitle();
		result = result * PRIME + ($matchedTitle == null ? 43 : $matchedTitle.hashCode());
		Object $thumbnail = this.getThumbnail();
		result = result * PRIME + ($thumbnail == null ? 43 : $thumbnail.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PagesItem(super="
				+ super.toString()
				+ ", description="
				+ this.getDescription()
				+ ", excerpt="
				+ this.getExcerpt()
				+ ", id="
				+ this.getId()
				+ ", key="
				+ this.getKey()
				+ ", matchedTitle="
				+ this.getMatchedTitle()
				+ ", thumbnail="
				+ this.getThumbnail()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
