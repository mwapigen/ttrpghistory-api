package online.hegner.mwapigen.ttrpghistory.common;

import org.jspecify.annotations.Nullable;
import java.util.Map;
import tools.jackson.databind.JsonNode;

/**
 * One API error or warning ("api message"). See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiErrorFormatter.php">includes/Api/ApiErrorFormatter.php</a>.
 * The same shape is used for both lists; {@code module} names the module that emitted the message
 * and {@code data} carries machine-readable error data.
 */
public class ApiMessage extends AnyJson {
	@Nullable private String code;
	@Nullable private String text;
	@Nullable private String module;
	@Nullable private Map<String, JsonNode> data;

	@Nullable
	public String getCode() {
		return this.code;
	}

	@Nullable
	public String getText() {
		return this.text;
	}

	@Nullable
	public String getModule() {
		return this.module;
	}

	@Nullable
	public Map<String, JsonNode> getData() {
		return this.data;
	}

	public void setCode(@Nullable String code) {
		this.code = code;
	}

	public void setText(@Nullable String text) {
		this.text = text;
	}

	public void setModule(@Nullable String module) {
		this.module = module;
	}

	public void setData(@Nullable Map<String, JsonNode> data) {
		this.data = data;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof ApiMessage)) return false;
		ApiMessage other = (ApiMessage) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$code = this.getCode();
		Object other$code = other.getCode();
		if (this$code == null ? other$code != null : !this$code.equals(other$code)) return false;
		Object this$text = this.getText();
		Object other$text = other.getText();
		if (this$text == null ? other$text != null : !this$text.equals(other$text)) return false;
		Object this$module = this.getModule();
		Object other$module = other.getModule();
		if (this$module == null ? other$module != null : !this$module.equals(other$module))
			return false;
		Object this$data = this.getData();
		Object other$data = other.getData();
		if (this$data == null ? other$data != null : !this$data.equals(other$data)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof ApiMessage;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $code = this.getCode();
		result = result * PRIME + ($code == null ? 43 : $code.hashCode());
		Object $text = this.getText();
		result = result * PRIME + ($text == null ? 43 : $text.hashCode());
		Object $module = this.getModule();
		result = result * PRIME + ($module == null ? 43 : $module.hashCode());
		Object $data = this.getData();
		result = result * PRIME + ($data == null ? 43 : $data.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "ApiMessage(super="
				+ super.toString()
				+ ", code="
				+ this.getCode()
				+ ", text="
				+ this.getText()
				+ ", module="
				+ this.getModule()
				+ ", data="
				+ this.getData()
				+ ")";
	}
}
