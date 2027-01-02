package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostOauth2ClientClientKeyResetSecretRequest extends AnyJson {
	@Nullable private String reason;

	@Nullable
	public String getReason() {
		return this.reason;
	}

	public void setReason(@Nullable String reason) {
		this.reason = reason;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PostOauth2ClientClientKeyResetSecretRequest)) return false;
		PostOauth2ClientClientKeyResetSecretRequest other =
				(PostOauth2ClientClientKeyResetSecretRequest) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$reason = this.getReason();
		Object other$reason = other.getReason();
		if (this$reason == null ? other$reason != null : !this$reason.equals(other$reason))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PostOauth2ClientClientKeyResetSecretRequest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $reason = this.getReason();
		result = result * PRIME + ($reason == null ? 43 : $reason.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PostOauth2ClientClientKeyResetSecretRequest(super="
				+ super.toString()
				+ ", reason="
				+ this.getReason()
				+ ")";
	}
}
