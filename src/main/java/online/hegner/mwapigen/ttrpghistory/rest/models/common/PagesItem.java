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

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PagesItem extends AnyJson {
	/** Short summary of the page topic or null if no summary exists. */
	private String description;

	/** Excerpt of the page content matching the search query */
	private String excerpt;

	/** Page identifier */
	private PageId id;

	/** Page title in URL-friendly format */
	private PageTitle key;

	/** The title of a page redirection from, if applicable, or null */
	@JsonProperty("matched_title")
	private PageTitle matchedTitle;

	/** Information about the thumbnail image for the page, or null if no thumbnail exists. */
	private PagesItemThumbnail thumbnail;

	/** Page title in reading-friendly format */
	private PageTitle title;
}
