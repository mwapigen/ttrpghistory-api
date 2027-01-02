package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/** the page the revision belongs to */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Page extends AnyJson {
	/** the page ID */
	private PageId id;

	/** the page title in URL form (unencoded) */
	private PageTitle key;

	/** the page title in human readable form */
	private PageTitle title;

	/** the page ID */
	public PageId getId() {
		return this.id;
	}

	/** the page title in URL form (unencoded) */
	public PageTitle getKey() {
		return this.key;
	}

	/** the page title in human readable form */
	public PageTitle getTitle() {
		return this.title;
	}

	/** the page ID */
	public void setId(PageId id) {
		this.id = id;
	}

	/** the page title in URL form (unencoded) */
	public void setKey(PageTitle key) {
		this.key = key;
	}

	/** the page title in human readable form */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Page)) return false;
		Page other = (Page) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$key = this.getKey();
		Object other$key = other.getKey();
		if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Page;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Page(super="
				+ super.toString()
				+ ", id="
				+ this.getId()
				+ ", key="
				+ this.getKey()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
