package online.hegner.mwapigen.ttrpghistory.common;

import org.jspecify.annotations.Nullable;

/** Exception types shared by the generated API clients. */
public class Exceptions {
	/** Thrown when a response fails model validation. */
	public static class ValidationException extends ApiRuntimeException {
		private final ApiResponse failed;

		/** Creates a validation exception for the failed response. */
		public ValidationException(String message, ApiResponse failed) {
			super("Failed validation: " + message + " on:\n" + failed);
			this.failed = failed;
		}

		public ApiResponse getFailed() {
			return this.failed;
		}

		public ValidationException(ApiResponse failed) {
			this.failed = failed;
		}
	}

	/** Checked API failure caused by an error response or parsing problem. */
	public static class ApiException extends java.io.IOException {
		@Nullable private ApiMessage apiError;

		@Nullable
		public ApiMessage getApiError() {
			return this.apiError;
		}

		public ApiException() {
			this((String) null, (Throwable) null);
		}

		public ApiException(String message) {
			this(message, (Throwable) null);
		}

		public ApiException(Throwable cause) {
			this(cause != null ? cause.getMessage() : null, cause);
		}

		public ApiException(String message, Throwable cause) {
			super(message);
			if (cause != null) super.initCause(cause);
		}
	}

	/** Thrown when a requested page does not exist. */
	public static class MissingPageException extends ApiException {
		public MissingPageException() {
			this((String) null, (Throwable) null);
		}

		public MissingPageException(String message) {
			this(message, (Throwable) null);
		}

		public MissingPageException(Throwable cause) {
			this(cause != null ? cause.getMessage() : null, cause);
		}

		public MissingPageException(String message, Throwable cause) {
			super(message);
			if (cause != null) super.initCause(cause);
		}
	}

	/** Unchecked wrapper for API/client runtime failures. */
	public static class ApiRuntimeException extends RuntimeException {
		public ApiRuntimeException() {
			this((String) null, (Throwable) null);
		}

		public ApiRuntimeException(String message) {
			this(message, (Throwable) null);
		}

		public ApiRuntimeException(Throwable cause) {
			this(cause != null ? cause.getMessage() : null, cause);
		}

		public ApiRuntimeException(String message, Throwable cause) {
			super(message);
			if (cause != null) super.initCause(cause);
		}
	}

	/** Creates a checked API exception from an API error message. */
	public static ApiException from(ApiMessage error) {
		var rawCode = error.getCode();
		var rawText = error.getText();
		var code = rawCode == null ? "" : rawCode;
		var text = rawText == null ? "" : rawText;
		ApiException e =
				switch (code) {
					case "missingtitle" -> new MissingPageException(text);
					default -> new ApiException(code + ": " + text);
				};
		e.apiError = error;
		return e;
	}
}
