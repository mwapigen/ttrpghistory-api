package online.hegner.mwapigen.ttrpghistory.common;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonAnyGetter;
import com.fasterxml.jackson.annotation.JsonAnySetter;
import org.jspecify.annotations.Nullable;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.JsonNode;
import tools.jackson.databind.ObjectMapper;
import tools.jackson.databind.json.JsonMapper;

/**
 * Base class for API models that keeps every JSON field the typed class does not declare. MediaWiki
 * has no machine-readable result schema, so this is the forward-compatibility escape hatch: unknown
 * data survives a round trip ({@link JsonAnyGetter}) and can be read either as a {@link JsonNode}
 * ({@link #get(String)}), as a typed value ({@link #get(String, TypeReference)}) or as a typed view
 * of the whole object ({@link #view(Class)}).
 *
 * <p>The backing map is allocated lazily the first time an unknown field is encountered; models
 * without unknown fields do not pay for an empty map.
 */
public abstract class AnyJson {
	private static final ObjectMapper JSON = JsonMapper.builder().build();
	@Nullable private Map<String, JsonNode> jsonFields;

	@JsonAnySetter
	void setJsonField(String key, @Nullable JsonNode value) {
		if (value == null) {
			if (jsonFields != null) {
				jsonFields.remove(key);
				if (jsonFields.isEmpty()) jsonFields = null;
			}
			return;
		}
		if (jsonFields == null) jsonFields = new LinkedHashMap<>();
		jsonFields.put(key, value);
	}

	/**
	 * Returns the retained unknown JSON fields keyed by raw name. The returned map is empty when no
	 * unknown fields were present and is never modifiable.
	 */
	@JsonAnyGetter
	public Map<String, JsonNode> getJsonFields() {
		return jsonFields == null
				? Collections.emptyMap()
				: Collections.unmodifiableMap(jsonFields);
	}

	/** Returns the raw value of a field not modeled by the typed class, or null. */
	@Nullable
	public JsonNode get(String key) {
		return jsonFields == null ? null : jsonFields.get(key);
	}

	/** Returns an unmodeled field converted to {@code type}, or null. */
	@Nullable
	public <T> T get(String key, TypeReference<T> type) {
		var node = jsonFields == null ? null : jsonFields.get(key);
		return node == null ? null : JSON.convertValue(node, type);
	}

	/**
	 * Converts this object (including its unmodeled fields) into a typed view. Useful for response
	 * data that is only needed in one place and does not warrant a permanent response class.
	 */
	public <T> T view(Class<T> type) {
		return JSON.convertValue(this, type);
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof AnyJson)) return false;
		AnyJson other = (AnyJson) o;
		if (!other.canEqual((Object) this)) return false;
		Object this$jsonFields = this.getJsonFields();
		Object other$jsonFields = other.getJsonFields();
		if (this$jsonFields == null
				? other$jsonFields != null
				: !this$jsonFields.equals(other$jsonFields)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof AnyJson;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		Object $jsonFields = this.getJsonFields();
		result = result * PRIME + ($jsonFields == null ? 43 : $jsonFields.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "AnyJson(jsonFields=" + this.getJsonFields() + ")";
	}
}
