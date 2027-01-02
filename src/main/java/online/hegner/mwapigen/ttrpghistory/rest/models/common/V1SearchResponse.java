package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import java.util.List;
import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Search results */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1SearchResponse extends AnyJson {
	/** List of search result pages */
	private List<PagesItem> pages;

	/** List of search result pages */
	public List<PagesItem> getPages() {
		return this.pages;
	}

	/** List of search result pages */
	public void setPages(List<PagesItem> pages) {
		this.pages = pages;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof V1SearchResponse)) return false;
		V1SearchResponse other = (V1SearchResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$pages = this.getPages();
		Object other$pages = other.getPages();
		if (this$pages == null ? other$pages != null : !this$pages.equals(other$pages))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof V1SearchResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $pages = this.getPages();
		result = result * PRIME + ($pages == null ? 43 : $pages.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "V1SearchResponse(super=" + super.toString() + ", pages=" + this.getPages() + ")";
	}
}
