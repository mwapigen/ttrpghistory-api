package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/**
 * One protection entry of a page ({@code prop=info&inprop=protection}). The expiry is a String
 * because MediaWiki reports {@code "infinity"} for indefinite protection; see {@code
 * ApiResult::formatExpiry()} and <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryInfo.php">includes/Api/ApiQueryInfo.php</a>.
 */
public class Protection extends AnyJson {
	private String type;
	private String level;

	/** ISO-8601 timestamp or {@code "infinity"} */
	private String expiry;

	@Nullable private Boolean cascade;

	public String getType() {
		return this.type;
	}

	public String getLevel() {
		return this.level;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	public String getExpiry() {
		return this.expiry;
	}

	@Nullable
	public Boolean getCascade() {
		return this.cascade;
	}

	public void setType(String type) {
		this.type = type;
	}

	public void setLevel(String level) {
		this.level = level;
	}

	/** ISO-8601 timestamp or {@code "infinity"} */
	public void setExpiry(String expiry) {
		this.expiry = expiry;
	}

	public void setCascade(@Nullable Boolean cascade) {
		this.cascade = cascade;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Protection)) return false;
		Protection other = (Protection) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$cascade = this.getCascade();
		Object other$cascade = other.getCascade();
		if (this$cascade == null ? other$cascade != null : !this$cascade.equals(other$cascade))
			return false;
		Object this$type = this.getType();
		Object other$type = other.getType();
		if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
		Object this$level = this.getLevel();
		Object other$level = other.getLevel();
		if (this$level == null ? other$level != null : !this$level.equals(other$level))
			return false;
		Object this$expiry = this.getExpiry();
		Object other$expiry = other.getExpiry();
		if (this$expiry == null ? other$expiry != null : !this$expiry.equals(other$expiry))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Protection;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $cascade = this.getCascade();
		result = result * PRIME + ($cascade == null ? 43 : $cascade.hashCode());
		Object $type = this.getType();
		result = result * PRIME + ($type == null ? 43 : $type.hashCode());
		Object $level = this.getLevel();
		result = result * PRIME + ($level == null ? 43 : $level.hashCode());
		Object $expiry = this.getExpiry();
		result = result * PRIME + ($expiry == null ? 43 : $expiry.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Protection(super="
				+ super.toString()
				+ ", type="
				+ this.getType()
				+ ", level="
				+ this.getLevel()
				+ ", expiry="
				+ this.getExpiry()
				+ ", cascade="
				+ this.getCascade()
				+ ")";
	}
}
