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

@Getter
@Setter
@EqualsAndHashCode(callSuper = true)
@ToString(callSuper = true)
@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostOauth2ClientRequest extends AnyJson {
	@JsonProperty("callback_is_prefix")
	private @Nullable Boolean callbackIsPrefix;

	@JsonProperty("callback_url")
	private @Nullable String callbackUrl;

	private @Nullable String description;
	private @Nullable String email;

	@JsonProperty("grant_types")
	private @Nullable String grantTypes;

	@JsonProperty("is_confidential")
	private @Nullable Boolean isConfidential;

	private @Nullable String name;

	@JsonProperty("owner_only")
	private @Nullable Boolean ownerOnly;

	private @Nullable String scopes;
	private @Nullable String version;
	private @Nullable String wiki;
}
