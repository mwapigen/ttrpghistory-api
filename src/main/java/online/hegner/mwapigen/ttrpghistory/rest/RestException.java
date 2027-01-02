package online.hegner.mwapigen.ttrpghistory.rest;

import online.hegner.mwapigen.ttrpghistory.common.Exceptions.ApiException;
import org.jspecify.annotations.Nullable;

/** Error returned by a MediaWiki REST API request. */
public class RestException extends ApiException {
	private final int status;
	@Nullable private final String errorKey;
	@Nullable private final String responseBody;

	/** Creates a REST exception for the given status and payload. */
	public RestException(
			int status, @Nullable String errorKey, String message, @Nullable String responseBody) {
		super(message);
		this.status = status;
		this.errorKey = errorKey;
		this.responseBody = responseBody;
	}

	public int getStatus() {
		return this.status;
	}

	@Nullable
	public String getErrorKey() {
		return this.errorKey;
	}

	@Nullable
	public String getResponseBody() {
		return this.responseBody;
	}
}
