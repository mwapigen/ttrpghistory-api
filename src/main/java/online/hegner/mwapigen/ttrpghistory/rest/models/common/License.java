package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Information about the wiki's license */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class License extends AnyJson {
	/** Name of the applicable license */
	@Nullable private String title;

	/** URL of the applicable license */
	@Nullable private String url;

	/** Name of the applicable license */
	@Nullable
	public String getTitle() {
		return this.title;
	}

	/** URL of the applicable license */
	@Nullable
	public String getUrl() {
		return this.url;
	}

	/** Name of the applicable license */
	public void setTitle(@Nullable String title) {
		this.title = title;
	}

	/** URL of the applicable license */
	public void setUrl(@Nullable String url) {
		this.url = url;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof License)) return false;
		License other = (License) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		Object this$url = this.getUrl();
		Object other$url = other.getUrl();
		if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof License;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		Object $url = this.getUrl();
		result = result * PRIME + ($url == null ? 43 : $url.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "License(super="
				+ super.toString()
				+ ", title="
				+ this.getTitle()
				+ ", url="
				+ this.getUrl()
				+ ")";
	}
}
