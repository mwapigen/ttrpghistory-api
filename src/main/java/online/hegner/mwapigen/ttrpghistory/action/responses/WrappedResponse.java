package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.ApiMessage;

/**
 * The top-level API envelope shared by every request. The module result is one of the unmodeled
 * fields (e.g. {@code query}, {@code parse}, {@code edit}) and is read with {@link #get(String)}.
 *
 * <p>See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiMain.php">includes/Api/ApiMain.php</a>
 * for errors/warnings, {@code includes/Api/ApiContinuationManager.php} for {@code continue}/{@code
 * batchcomplete}, and {@code includes/Api/ApiResult.php} for {@code limits}.
 */
public class WrappedResponse extends AnyJson {
	@Nullable private Boolean batchcomplete;

	@JsonProperty("query-continue-offset")
	@Nullable
	private Integer queryContinueOffset;

	@Nullable private List<ApiMessage> warnings;
	@Nullable private List<ApiMessage> errors;

	@JsonProperty("continue")
	@Nullable
	private Map<String, String> continueMap;

	/** effective limits when a request used {@code limit=max} */
	@Nullable private Map<String, Integer> limits;

	@Nullable
	public Boolean getBatchcomplete() {
		return this.batchcomplete;
	}

	@Nullable
	public Integer getQueryContinueOffset() {
		return this.queryContinueOffset;
	}

	@Nullable
	public List<ApiMessage> getWarnings() {
		return this.warnings;
	}

	@Nullable
	public List<ApiMessage> getErrors() {
		return this.errors;
	}

	@Nullable
	public Map<String, String> getContinueMap() {
		return this.continueMap;
	}

	/** effective limits when a request used {@code limit=max} */
	@Nullable
	public Map<String, Integer> getLimits() {
		return this.limits;
	}

	public void setBatchcomplete(@Nullable Boolean batchcomplete) {
		this.batchcomplete = batchcomplete;
	}

	public void setQueryContinueOffset(@Nullable Integer queryContinueOffset) {
		this.queryContinueOffset = queryContinueOffset;
	}

	public void setWarnings(@Nullable List<ApiMessage> warnings) {
		this.warnings = warnings;
	}

	public void setErrors(@Nullable List<ApiMessage> errors) {
		this.errors = errors;
	}

	public void setContinueMap(@Nullable Map<String, String> continueMap) {
		this.continueMap = continueMap;
	}

	/** effective limits when a request used {@code limit=max} */
	public void setLimits(@Nullable Map<String, Integer> limits) {
		this.limits = limits;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof WrappedResponse)) return false;
		WrappedResponse other = (WrappedResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$batchcomplete = this.getBatchcomplete();
		Object other$batchcomplete = other.getBatchcomplete();
		if (this$batchcomplete == null
				? other$batchcomplete != null
				: !this$batchcomplete.equals(other$batchcomplete)) return false;
		Object this$queryContinueOffset = this.getQueryContinueOffset();
		Object other$queryContinueOffset = other.getQueryContinueOffset();
		if (this$queryContinueOffset == null
				? other$queryContinueOffset != null
				: !this$queryContinueOffset.equals(other$queryContinueOffset)) return false;
		Object this$warnings = this.getWarnings();
		Object other$warnings = other.getWarnings();
		if (this$warnings == null ? other$warnings != null : !this$warnings.equals(other$warnings))
			return false;
		Object this$errors = this.getErrors();
		Object other$errors = other.getErrors();
		if (this$errors == null ? other$errors != null : !this$errors.equals(other$errors))
			return false;
		Object this$continueMap = this.getContinueMap();
		Object other$continueMap = other.getContinueMap();
		if (this$continueMap == null
				? other$continueMap != null
				: !this$continueMap.equals(other$continueMap)) return false;
		Object this$limits = this.getLimits();
		Object other$limits = other.getLimits();
		if (this$limits == null ? other$limits != null : !this$limits.equals(other$limits))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof WrappedResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $batchcomplete = this.getBatchcomplete();
		result = result * PRIME + ($batchcomplete == null ? 43 : $batchcomplete.hashCode());
		Object $queryContinueOffset = this.getQueryContinueOffset();
		result =
				result * PRIME
						+ ($queryContinueOffset == null ? 43 : $queryContinueOffset.hashCode());
		Object $warnings = this.getWarnings();
		result = result * PRIME + ($warnings == null ? 43 : $warnings.hashCode());
		Object $errors = this.getErrors();
		result = result * PRIME + ($errors == null ? 43 : $errors.hashCode());
		Object $continueMap = this.getContinueMap();
		result = result * PRIME + ($continueMap == null ? 43 : $continueMap.hashCode());
		Object $limits = this.getLimits();
		result = result * PRIME + ($limits == null ? 43 : $limits.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "WrappedResponse(super="
				+ super.toString()
				+ ", batchcomplete="
				+ this.getBatchcomplete()
				+ ", queryContinueOffset="
				+ this.getQueryContinueOffset()
				+ ", warnings="
				+ this.getWarnings()
				+ ", errors="
				+ this.getErrors()
				+ ", continueMap="
				+ this.getContinueMap()
				+ ", limits="
				+ this.getLimits()
				+ ")";
	}
}
