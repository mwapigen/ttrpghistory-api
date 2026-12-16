package online.hegner.mwapigen.ttrpghistory.common;

/**
 * Marker interface for typed API responses. Responses may validate themselves
 * after deserialization; the executor calls {@link #validate()} exactly once,
 * after continuation batches have been merged.
 */
public interface ApiResponse {

	public default void validate() {}
}
