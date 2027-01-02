package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleLinksLanguageResponseItem extends AnyJson {
	/** Language code */
	private String code;

	/** Translated page title in URL-friendly format */
	private PageTitle key;

	/** Translated language name */
	private String name;

	/** Translated page title in reading-friendly format */
	private PageTitle title;

	/** Language code */
	public String getCode() {
		return this.code;
	}

	/** Translated page title in URL-friendly format */
	public PageTitle getKey() {
		return this.key;
	}

	/** Translated language name */
	public String getName() {
		return this.name;
	}

	/** Translated page title in reading-friendly format */
	public PageTitle getTitle() {
		return this.title;
	}

	/** Language code */
	public void setCode(String code) {
		this.code = code;
	}

	/** Translated page title in URL-friendly format */
	public void setKey(PageTitle key) {
		this.key = key;
	}

	/** Translated language name */
	public void setName(String name) {
		this.name = name;
	}

	/** Translated page title in reading-friendly format */
	public void setTitle(PageTitle title) {
		this.title = title;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof GetV1PageTitleLinksLanguageResponseItem)) return false;
		GetV1PageTitleLinksLanguageResponseItem other = (GetV1PageTitleLinksLanguageResponseItem) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$code = this.getCode();
		Object other$code = other.getCode();
		if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
		Object this$key = this.getKey();
		Object other$key = other.getKey();
		if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
		Object this$name = this.getName();
		Object other$name = other.getName();
		if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof GetV1PageTitleLinksLanguageResponseItem;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $code = this.getCode();
		result = result * PRIME + ($code == null ? 43 : $code.hashCode());
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $name = this.getName();
		result = result * PRIME + ($name == null ? 43 : $name.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "GetV1PageTitleLinksLanguageResponseItem(super="
				+ super.toString()
				+ ", code="
				+ this.getCode()
				+ ", key="
				+ this.getKey()
				+ ", name="
				+ this.getName()
				+ ", title="
				+ this.getTitle()
				+ ")";
	}
}
