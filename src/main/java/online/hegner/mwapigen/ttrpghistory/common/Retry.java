package online.hegner.mwapigen.ttrpghistory.common;

import java.util.concurrent.Callable;
import java.util.function.Consumer;
import org.jspecify.annotations.Nullable;

/** Retry strategy configuration and execution helpers. */
public class Retry {
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(Retry.class);

	/** Default maximum number of attempts. */
	public static final int DEFAULT_MAX_ATTEMPTS = 10;

	/** Default delay between attempts in seconds. */
	public static final int DEFAULT_DELAY_SECONDS = 30;

	/** the default policy: up to ten attempts with a fixed delay */
	public static final RetryStrategy DEFAULT =
			new RetryStrategy() {
				/** {@inheritDoc} */
				@Override
				@Nullable
				public <T> T execute(Callable<T> action, Consumer<RetryContext> onFailure) {
					return times(action, DEFAULT_MAX_ATTEMPTS, DEFAULT_DELAY_SECONDS, onFailure);
				}
			};

	/** a policy with the given attempt count and fixed delay */
	public static RetryStrategy of(int n, int delaySeconds) {
		return new RetryStrategy() {
			/** {@inheritDoc} */
			@Override
			@Nullable
			public <T> T execute(Callable<T> action, Consumer<RetryContext> onFailure) {
				return times(action, n, delaySeconds, onFailure);
			}
		};
	}

	/** Executes an action up to {@code n} times with a fixed delay. */
	@Nullable
	public static <T> T times(
			Callable<T> function, int n, int delaySeconds, Consumer<RetryContext> onFailure) {
		int run = 0;
		@Nullable RetryException exception = null;
		while (true) {
			try {
				return function.call();
			} catch (Exception e) {
				run++;
				if (exception == null) {
					exception = new RetryException("Failed after (at most) " + n + " retries", e);
				} else {
					exception.addSuppressed(e);
				}
				var ctx = new RetryContext(true, e, true);
				try {
					onFailure.accept(ctx);
				} catch (Exception e1) {
					exception.addSuppressed(e1);
				}
				if (run >= n || !ctx.isRetry()) {
					throw exception;
				}
				log.info("Failed {} times, will retry in {}s", run, delaySeconds, e);
				if (delaySeconds > 0 && ctx.isDoWait()) {
					try {
						Thread.sleep(delaySeconds * 1000L);
					} catch (InterruptedException ie) {
						Thread.currentThread().interrupt();
					}
				}
			}
		}
	}

	/** Thrown when all retry attempts are exhausted. */
	public static class RetryException extends RuntimeException {
		public RetryException() {
			this((String) null, (Throwable) null);
		}

		public RetryException(String message) {
			this(message, (Throwable) null);
		}

		public RetryException(Throwable cause) {
			this(cause != null ? cause.getMessage() : null, cause);
		}

		public RetryException(String message, Throwable cause) {
			super(message);
			if (cause != null) super.initCause(cause);
		}
	}

	/** Per-attempt retry context passed to failure callbacks. */
	public static class RetryContext {
		private boolean doWait;
		private Exception exception;
		private boolean retry;

		public boolean isDoWait() {
			return this.doWait;
		}

		public Exception getException() {
			return this.exception;
		}

		public boolean isRetry() {
			return this.retry;
		}

		public void setDoWait(boolean doWait) {
			this.doWait = doWait;
		}

		public void setException(Exception exception) {
			this.exception = exception;
		}

		public void setRetry(boolean retry) {
			this.retry = retry;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof Retry.RetryContext)) return false;
			Retry.RetryContext other = (Retry.RetryContext) o;
			if (!other.canEqual((Object) this)) return false;
			if (this.isDoWait() != other.isDoWait()) return false;
			if (this.isRetry() != other.isRetry()) return false;
			Object this$exception = this.getException();
			Object other$exception = other.getException();
			if (this$exception == null
					? other$exception != null
					: !this$exception.equals(other$exception)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof Retry.RetryContext;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = 1;
			result = result * PRIME + (this.isDoWait() ? 79 : 97);
			result = result * PRIME + (this.isRetry() ? 79 : 97);
			Object $exception = this.getException();
			result = result * PRIME + ($exception == null ? 43 : $exception.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "Retry.RetryContext(doWait="
					+ this.isDoWait()
					+ ", exception="
					+ this.getException()
					+ ", retry="
					+ this.isRetry()
					+ ")";
		}

		public RetryContext(boolean doWait, Exception exception, boolean retry) {
			this.doWait = doWait;
			this.exception = exception;
			this.retry = retry;
		}
	}
}
