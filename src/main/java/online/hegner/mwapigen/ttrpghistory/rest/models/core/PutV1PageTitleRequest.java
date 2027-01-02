package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PutV1PageTitleRequest extends AnyJson {
	private String comment;

	@JsonProperty("content_model")
	@Nullable
	private String contentModel;

	@Nullable private V1PageLatest latest;
	private String source;
	@Nullable private String token;

	public String getComment() {
		return this.comment;
	}

	@Nullable
	public String getContentModel() {
		return this.contentModel;
	}

	@Nullable
	public V1PageLatest getLatest() {
		return this.latest;
	}

	public String getSource() {
		return this.source;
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

	public void setLatest(@Nullable V1PageLatest latest) {
		this.latest = latest;
	}

	public void setSource(String source) {
		this.source = source;
	}

	public void setToken(@Nullable String token) {
		this.token = token;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PutV1PageTitleRequest)) return false;
		PutV1PageTitleRequest other = (PutV1PageTitleRequest) o;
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
		Object this$latest = this.getLatest();
		Object other$latest = other.getLatest();
		if (this$latest == null ? other$latest != null : !this$latest.equals(other$latest))
			return false;
		Object this$source = this.getSource();
		Object other$source = other.getSource();
		if (this$source == null ? other$source != null : !this$source.equals(other$source))
			return false;
		Object this$token = this.getToken();
		Object other$token = other.getToken();
		if (this$token == null ? other$token != null : !this$token.equals(other$token))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PutV1PageTitleRequest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $contentModel = this.getContentModel();
		result = result * PRIME + ($contentModel == null ? 43 : $contentModel.hashCode());
		Object $latest = this.getLatest();
		result = result * PRIME + ($latest == null ? 43 : $latest.hashCode());
		Object $source = this.getSource();
		result = result * PRIME + ($source == null ? 43 : $source.hashCode());
		Object $token = this.getToken();
		result = result * PRIME + ($token == null ? 43 : $token.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PutV1PageTitleRequest(super="
				+ super.toString()
				+ ", comment="
				+ this.getComment()
				+ ", contentModel="
				+ this.getContentModel()
				+ ", latest="
				+ this.getLatest()
				+ ", source="
				+ this.getSource()
				+ ", token="
				+ this.getToken()
				+ ")";
	}
}
