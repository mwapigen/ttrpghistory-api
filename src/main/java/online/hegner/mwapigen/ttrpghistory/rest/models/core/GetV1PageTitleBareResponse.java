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

/** Page without content */
@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class GetV1PageTitleBareResponse extends AnyJson {
	/** Page content type */
	@JsonProperty("content_model")
	private @Nullable String contentModel;

	/** API route to fetch the content of the page in HTML */
	@JsonProperty("html_url")
	private @Nullable String htmlUrl;

	/** Page identifier */
	private @Nullable Long id;

	/** Page title in URL-friendly format */
	private @Nullable String key;

	/** Information about the latest revision */
	private @Nullable V1PageLatest latest;

	/** Information about the wiki's license */
	private @Nullable License license;

	/** Page title */
	private @Nullable String title;
}
