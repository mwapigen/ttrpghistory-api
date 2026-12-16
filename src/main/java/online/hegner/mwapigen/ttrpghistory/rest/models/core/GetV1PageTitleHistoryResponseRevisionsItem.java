package online.hegner.mwapigen.ttrpghistory.rest.models.core;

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
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleHistoryResponseRevisionsItem extends AnyJson {
	/** The comment the author associated with the revision */
	private @Nullable String comment;

	/** Change in size between this revision and the preceding one; null if not available */
	private @Nullable Long delta;

	/** Unique revision identifier */
	private @Nullable Long id;

	/** True if the edit is marked as minor */
	private @Nullable Boolean minor;

	/** Size of the revision in bytes */
	private @Nullable Long size;

	private @Nullable Instant timestamp;

	/** Information about the user who made the revision */
	private @Nullable User user;
}
