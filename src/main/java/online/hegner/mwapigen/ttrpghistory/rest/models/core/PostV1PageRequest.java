package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostV1PageRequest extends AnyJson {
	private String comment;

	@JsonProperty("content_model")
	@Nullable
	private String contentModel;

	private String source;
	private MWRef title;
	@Nullable private String token;

	public String getComment() {
		return this.comment;
	}

	@Nullable
	public String getContentModel() {
		return this.contentModel;
	}

	public String getSource() {
		return this.source;
	}

	public MWRef getTitle() {
		return this.title;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	public void setComment(String comment) {
		this.comment = comment;
	}

	public void setContentModel(@Nullable String contentModel) {
		this.contentModel = contentModel;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public void setTitle(MWRef title) {
		this.title = title;
	}

	public void setToken(@Nullable String token) {
		this.token = token;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PostV1PageRequest)) return false;
		PostV1PageRequest other = (PostV1PageRequest) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$contentModel = this.getContentModel();
		Object other$contentModel = other.getContentModel();
		if (this$contentModel == null
				? other$contentModel != null
				: !this$contentModel.equals(other$contentModel)) return false;
		Object this$source = this.getSource();
		Object other$source = other.getSource();
		if (this$source == null ? other$source != null : !this$source.equals(other$source))
			return false;
		Object this$title = this.getTitle();
		Object other$title = other.getTitle();
		if (this$title == null ? other$title != null : !this$title.equals(other$title))
			return false;
		Object this$token = this.getToken();
		Object other$token = other.getToken();
		if (this$token == null ? other$token != null : !this$token.equals(other$token))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PostV1PageRequest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $contentModel = this.getContentModel();
		result = result * PRIME + ($contentModel == null ? 43 : $contentModel.hashCode());
		Object $source = this.getSource();
		result = result * PRIME + ($source == null ? 43 : $source.hashCode());
		Object $title = this.getTitle();
		result = result * PRIME + ($title == null ? 43 : $title.hashCode());
		Object $token = this.getToken();
		result = result * PRIME + ($token == null ? 43 : $token.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PostV1PageRequest(super="
				+ super.toString()
				+ ", comment="
				+ this.getComment()
				+ ", contentModel="
				+ this.getContentModel()
				+ ", source="
				+ this.getSource()
				+ ", title="
				+ this.getTitle()
				+ ", token="
				+ this.getToken()
				+ ")";
	}
}
