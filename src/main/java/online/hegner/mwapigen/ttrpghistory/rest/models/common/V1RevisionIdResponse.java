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

/** revision meta-data */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1RevisionIdResponse extends AnyJson {
	/** The comment the author associated with the revision */
	private @Nullable String comment;

	@JsonProperty("content_model")
	private @Nullable String contentModel;

	/** The difference in size compared to the previous revision. */
	private @Nullable Long delta;

	/** Revision id */
	private @Nullable Long id;

	/** license information for the revision content */
	private @Nullable License license;

	/** Whether the author of the revision conidered it minor. */
	private @Nullable Boolean minor;

	/** the page the revision belongs to */
	private @Nullable Page page;

	/** The size of the revision, in no particular measure. */
	private @Nullable Long size;

	private @Nullable Instant timestamp;
}
