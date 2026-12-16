package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import java.time.Instant;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Original file details */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class Original extends AnyJson {
	/** The length of the video, audio, or multimedia file or null for other media types */
	private @Nullable Double duration;

	/** Maximum recommended image height in pixels or null if not available */
	private @Nullable Long height;

	/** The file type */
	private @Nullable String mediatype;

	/** File size in bytes or null if not available */
	private @Nullable Long size;

	/** URL to download the file */
	private @Nullable String url;

	/** Maximum recommended image width in pixels or null if not available */
	private @Nullable Long width;
}
