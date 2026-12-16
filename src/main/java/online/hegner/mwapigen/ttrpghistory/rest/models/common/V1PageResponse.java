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

/** Page with source (usually wikitext) */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class V1PageResponse extends AnyJson {
	/** Page content type */
	@JsonProperty("content_model")
	private @Nullable String contentModel;

	/** Page identifier */
	private @Nullable Long id;

	/** Page title in URL-friendly format */
	private @Nullable String key;

	/** Information about the latest revision */
	private @Nullable V1PageLatest latest;

	/** Information about the wiki's license */
	private @Nullable License license;

	/** Latest page content in the format specified by the content_model property */
	private @Nullable String source;

	/** Page title */
	private @Nullable String title;
}
