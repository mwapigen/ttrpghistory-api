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
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/** revision meta-data */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1RevisionIdResponse extends AnyJson {
	/** The comment the author associated with the revision */
	private String comment;

	@JsonProperty("content_model")
	private String contentModel;

	/** The difference in size compared to the previous revision. */
	private Long delta;

	/** Revision id */
	private Long id;

	/** license information for the revision content */
	private License license;

	/** Whether the author of the revision conidered it minor. */
	private Boolean minor;

	/** the page the revision belongs to */
	private Page page;

	/** The size of the revision, in no particular measure. */
	private Long size;

	private Instant timestamp;
}
