package online.hegner.mwapigen.ttrpghistory.action.responses;

import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import tools.jackson.databind.JsonNode;

/**
 * Response of <a href="https://www.mediawiki.org/wiki/API:Upload">action=upload</a>. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiUpload.php">includes/Api/ApiUpload.php</a>.
 * {@code result} is used for normal, stashed, chunked and async uploads; {@code warnings} is keyed
 * by warning type (e.g. {@code exists}, {@code duplicate}) with type-specific values.
 */
public class UploadResponse extends AnyJson implements ApiResponse {
	/** Possible outcomes of an upload request. */
	public enum Result {
		Success,
		Warning,
		Poll,
		Continue,
		Failure;
	}

	private Result result;
	@Nullable private PageTitle filename;
	@Nullable private String filekey;

	/** backward-compatible alias of {@link #filekey} */
	@Nullable private String sessionkey;

	/** async/chunked upload stage, e.g. {@code uploading}, {@code assembling}, {@code queued} */
	@Nullable private String stage;

	@Nullable private Long offset;
	@Nullable private UploadWarnings warnings;
	@Nullable private ImageInfo imageinfo;

	/** Typical upload warning fields; unknown warning keys remain in AnyJson. */
	public static class UploadWarnings extends AnyJson {
		@Nullable private PageTitle exists;
		@Nullable private List<PageTitle> duplicate;

		@JsonProperty("duplicate-archive")
		@Nullable
		private PageTitle duplicateArchive;

		@Nullable private PageTitle fileexists;
		@Nullable private PageTitle filemissing;
		@Nullable private PageTitle badfilename;
		@Nullable private PageTitle emptyfile;
		@Nullable private PageTitle filewasdeleted;

		@JsonProperty("no-change")
		@Nullable
		private PageTitle noChange;

		@JsonProperty("verification-error")
		@Nullable
		private JsonNode verificationError;

		@Nullable
		public PageTitle getExists() {
			return this.exists;
		}

		@Nullable
		public List<PageTitle> getDuplicate() {
			return this.duplicate;
		}

		@Nullable
		public PageTitle getDuplicateArchive() {
			return this.duplicateArchive;
		}

		@Nullable
		public PageTitle getFileexists() {
			return this.fileexists;
		}

		@Nullable
		public PageTitle getFilemissing() {
			return this.filemissing;
		}

		@Nullable
		public PageTitle getBadfilename() {
			return this.badfilename;
		}

		@Nullable
		public PageTitle getEmptyfile() {
			return this.emptyfile;
		}

		@Nullable
		public PageTitle getFilewasdeleted() {
			return this.filewasdeleted;
		}

		@Nullable
		public PageTitle getNoChange() {
			return this.noChange;
		}

		@Nullable
		public JsonNode getVerificationError() {
			return this.verificationError;
		}

		public void setExists(@Nullable PageTitle exists) {
			this.exists = exists;
		}

		public void setDuplicate(@Nullable List<PageTitle> duplicate) {
			this.duplicate = duplicate;
		}

		public void setDuplicateArchive(@Nullable PageTitle duplicateArchive) {
			this.duplicateArchive = duplicateArchive;
		}

		public void setFileexists(@Nullable PageTitle fileexists) {
			this.fileexists = fileexists;
		}

		public void setFilemissing(@Nullable PageTitle filemissing) {
			this.filemissing = filemissing;
		}

		public void setBadfilename(@Nullable PageTitle badfilename) {
			this.badfilename = badfilename;
		}

		public void setEmptyfile(@Nullable PageTitle emptyfile) {
			this.emptyfile = emptyfile;
		}

		public void setFilewasdeleted(@Nullable PageTitle filewasdeleted) {
			this.filewasdeleted = filewasdeleted;
		}

		public void setNoChange(@Nullable PageTitle noChange) {
			this.noChange = noChange;
		}

		public void setVerificationError(@Nullable JsonNode verificationError) {
			this.verificationError = verificationError;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof UploadResponse.UploadWarnings)) return false;
			UploadResponse.UploadWarnings other = (UploadResponse.UploadWarnings) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$exists = this.getExists();
			Object other$exists = other.getExists();
			if (this$exists == null ? other$exists != null : !this$exists.equals(other$exists))
				return false;
			Object this$duplicate = this.getDuplicate();
			Object other$duplicate = other.getDuplicate();
			if (this$duplicate == null
					? other$duplicate != null
					: !this$duplicate.equals(other$duplicate)) return false;
			Object this$duplicateArchive = this.getDuplicateArchive();
			Object other$duplicateArchive = other.getDuplicateArchive();
			if (this$duplicateArchive == null
					? other$duplicateArchive != null
					: !this$duplicateArchive.equals(other$duplicateArchive)) return false;
			Object this$fileexists = this.getFileexists();
			Object other$fileexists = other.getFileexists();
			if (this$fileexists == null
					? other$fileexists != null
					: !this$fileexists.equals(other$fileexists)) return false;
			Object this$filemissing = this.getFilemissing();
			Object other$filemissing = other.getFilemissing();
			if (this$filemissing == null
					? other$filemissing != null
					: !this$filemissing.equals(other$filemissing)) return false;
			Object this$badfilename = this.getBadfilename();
			Object other$badfilename = other.getBadfilename();
			if (this$badfilename == null
					? other$badfilename != null
					: !this$badfilename.equals(other$badfilename)) return false;
			Object this$emptyfile = this.getEmptyfile();
			Object other$emptyfile = other.getEmptyfile();
			if (this$emptyfile == null
					? other$emptyfile != null
					: !this$emptyfile.equals(other$emptyfile)) return false;
			Object this$filewasdeleted = this.getFilewasdeleted();
			Object other$filewasdeleted = other.getFilewasdeleted();
			if (this$filewasdeleted == null
					? other$filewasdeleted != null
					: !this$filewasdeleted.equals(other$filewasdeleted)) return false;
			Object this$noChange = this.getNoChange();
			Object other$noChange = other.getNoChange();
			if (this$noChange == null
					? other$noChange != null
					: !this$noChange.equals(other$noChange)) return false;
			Object this$verificationError = this.getVerificationError();
			Object other$verificationError = other.getVerificationError();
			if (this$verificationError == null
					? other$verificationError != null
					: !this$verificationError.equals(other$verificationError)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof UploadResponse.UploadWarnings;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $exists = this.getExists();
			result = result * PRIME + ($exists == null ? 43 : $exists.hashCode());
			Object $duplicate = this.getDuplicate();
			result = result * PRIME + ($duplicate == null ? 43 : $duplicate.hashCode());
			Object $duplicateArchive = this.getDuplicateArchive();
			result =
					result * PRIME
							+ ($duplicateArchive == null ? 43 : $duplicateArchive.hashCode());
			Object $fileexists = this.getFileexists();
			result = result * PRIME + ($fileexists == null ? 43 : $fileexists.hashCode());
			Object $filemissing = this.getFilemissing();
			result = result * PRIME + ($filemissing == null ? 43 : $filemissing.hashCode());
			Object $badfilename = this.getBadfilename();
			result = result * PRIME + ($badfilename == null ? 43 : $badfilename.hashCode());
			Object $emptyfile = this.getEmptyfile();
			result = result * PRIME + ($emptyfile == null ? 43 : $emptyfile.hashCode());
			Object $filewasdeleted = this.getFilewasdeleted();
			result = result * PRIME + ($filewasdeleted == null ? 43 : $filewasdeleted.hashCode());
			Object $noChange = this.getNoChange();
			result = result * PRIME + ($noChange == null ? 43 : $noChange.hashCode());
			Object $verificationError = this.getVerificationError();
			result =
					result * PRIME
							+ ($verificationError == null ? 43 : $verificationError.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "UploadResponse.UploadWarnings(super="
					+ super.toString()
					+ ", exists="
					+ this.getExists()
					+ ", duplicate="
					+ this.getDuplicate()
					+ ", duplicateArchive="
					+ this.getDuplicateArchive()
					+ ", fileexists="
					+ this.getFileexists()
					+ ", filemissing="
					+ this.getFilemissing()
					+ ", badfilename="
					+ this.getBadfilename()
					+ ", emptyfile="
					+ this.getEmptyfile()
					+ ", filewasdeleted="
					+ this.getFilewasdeleted()
					+ ", noChange="
					+ this.getNoChange()
					+ ", verificationError="
					+ this.getVerificationError()
					+ ")";
		}
	}

	public Result getResult() {
		return this.result;
	}

	@Nullable
	public PageTitle getFilename() {
		return this.filename;
	}

	@Nullable
	public String getFilekey() {
		return this.filekey;
	}

	/** backward-compatible alias of {@link #filekey} */
	@Nullable
	public String getSessionkey() {
		return this.sessionkey;
	}

	/** async/chunked upload stage, e.g. {@code uploading}, {@code assembling}, {@code queued} */
	@Nullable
	public String getStage() {
		return this.stage;
	}

	@Nullable
	public Long getOffset() {
		return this.offset;
	}

	@Nullable
	public UploadWarnings getWarnings() {
		return this.warnings;
	}

	@Nullable
	public ImageInfo getImageinfo() {
		return this.imageinfo;
	}

	public void setResult(Result result) {
		this.result = result;
	}

	public void setFilename(@Nullable PageTitle filename) {
		this.filename = filename;
	}

	public void setFilekey(@Nullable String filekey) {
		this.filekey = filekey;
	}

	/** backward-compatible alias of {@link #filekey} */
	public void setSessionkey(@Nullable String sessionkey) {
		this.sessionkey = sessionkey;
	}

	/** async/chunked upload stage, e.g. {@code uploading}, {@code assembling}, {@code queued} */
	public void setStage(@Nullable String stage) {
		this.stage = stage;
	}

	public void setOffset(@Nullable Long offset) {
		this.offset = offset;
	}

	public void setWarnings(@Nullable UploadWarnings warnings) {
		this.warnings = warnings;
	}

	public void setImageinfo(@Nullable ImageInfo imageinfo) {
		this.imageinfo = imageinfo;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof UploadResponse)) return false;
		UploadResponse other = (UploadResponse) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$offset = this.getOffset();
		Object other$offset = other.getOffset();
		if (this$offset == null ? other$offset != null : !this$offset.equals(other$offset))
			return false;
		Object this$result = this.getResult();
		Object other$result = other.getResult();
		if (this$result == null ? other$result != null : !this$result.equals(other$result))
			return false;
		Object this$filename = this.getFilename();
		Object other$filename = other.getFilename();
		if (this$filename == null ? other$filename != null : !this$filename.equals(other$filename))
			return false;
		Object this$filekey = this.getFilekey();
		Object other$filekey = other.getFilekey();
		if (this$filekey == null ? other$filekey != null : !this$filekey.equals(other$filekey))
			return false;
		Object this$sessionkey = this.getSessionkey();
		Object other$sessionkey = other.getSessionkey();
		if (this$sessionkey == null
				? other$sessionkey != null
				: !this$sessionkey.equals(other$sessionkey)) return false;
		Object this$stage = this.getStage();
		Object other$stage = other.getStage();
		if (this$stage == null ? other$stage != null : !this$stage.equals(other$stage))
			return false;
		Object this$warnings = this.getWarnings();
		Object other$warnings = other.getWarnings();
		if (this$warnings == null ? other$warnings != null : !this$warnings.equals(other$warnings))
			return false;
		Object this$imageinfo = this.getImageinfo();
		Object other$imageinfo = other.getImageinfo();
		if (this$imageinfo == null
				? other$imageinfo != null
				: !this$imageinfo.equals(other$imageinfo)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof UploadResponse;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $offset = this.getOffset();
		result = result * PRIME + ($offset == null ? 43 : $offset.hashCode());
		Object $result = this.getResult();
		result = result * PRIME + ($result == null ? 43 : $result.hashCode());
		Object $filename = this.getFilename();
		result = result * PRIME + ($filename == null ? 43 : $filename.hashCode());
		Object $filekey = this.getFilekey();
		result = result * PRIME + ($filekey == null ? 43 : $filekey.hashCode());
		Object $sessionkey = this.getSessionkey();
		result = result * PRIME + ($sessionkey == null ? 43 : $sessionkey.hashCode());
		Object $stage = this.getStage();
		result = result * PRIME + ($stage == null ? 43 : $stage.hashCode());
		Object $warnings = this.getWarnings();
		result = result * PRIME + ($warnings == null ? 43 : $warnings.hashCode());
		Object $imageinfo = this.getImageinfo();
		result = result * PRIME + ($imageinfo == null ? 43 : $imageinfo.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "UploadResponse(super="
				+ super.toString()
				+ ", result="
				+ this.getResult()
				+ ", filename="
				+ this.getFilename()
				+ ", filekey="
				+ this.getFilekey()
				+ ", sessionkey="
				+ this.getSessionkey()
				+ ", stage="
				+ this.getStage()
				+ ", offset="
				+ this.getOffset()
				+ ", warnings="
				+ this.getWarnings()
				+ ", imageinfo="
				+ this.getImageinfo()
				+ ")";
	}
}
