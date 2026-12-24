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
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import online.hegner.mwapigen.ttrpghistory.rest.models.common.*;

/** Information about the file */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1FileTitleResponse extends AnyJson {
	/** URL for the page describing the file, including license information and other metadata */
	@JsonProperty("file_description_url")
	private String fileDescriptionUrl;

	/** Information about the latest revision to the file */
	private V1Latest latest;

	/** Original file details */
	private Original original;

	/**
	 * Information about the file's preferred preview format, original format, and thumbnail format
	 */
	private Original preferred;

	/** Thumbnail information */
	private Original thumbnail;

	/** File title */
	private PageTitle title;
}
