package online.hegner.mwapigen.ttrpghistory.action.responses;

import java.util.Objects;
import com.fasterxml.jackson.annotation.JacksonInject;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.Site;
import org.jspecify.annotations.Nullable;
import tools.jackson.databind.JsonNode;

/**
 * One Semantic Media Wiki data item: the declared {@link SMWPropertyType} and its value converted
 * to the corresponding Java type.
 */
public class SMWDataItem {
	private final SMWPropertyType type;
	@Nullable private final Object item;

	public SMWDataItem(SMWPropertyType type, @Nullable Object item) {
		this.type = Objects.requireNonNull(type, "type");
		this.item = item;
	}

	/** Deserializes one data item, converting its value according to the type. */
	@JsonCreator
	public static SMWDataItem fromJson(
			@JacksonInject Site site,
			@JsonProperty("type") @Nullable JsonNode type,
			@JsonProperty("item") @Nullable JsonNode item) {
		var resolvedType = SMWPropertyType.of(type);
		if (resolvedType == SMWPropertyType.PAGE && item != null && item.isObject())
			return new SMWDataItem(resolvedType, SMWSubject.fromJson(site, item));
		return new SMWDataItem(resolvedType, resolvedType.convertToJava(site, item));
	}

	/** Convenience alias for {@link #getItem()}. */
	@JsonIgnore
	@Nullable
	public Object getValue() {
		return item;
	}

	public SMWPropertyType getType() {
		return this.type;
	}

	@Nullable
	public Object getItem() {
		return this.item;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof SMWDataItem)) return false;
		SMWDataItem other = (SMWDataItem) o;
		if (!other.canEqual((Object) this)) return false;
		Object this$type = this.getType();
		Object other$type = other.getType();
		if (this$type == null ? other$type != null : !this$type.equals(other$type)) return false;
		Object this$item = this.getItem();
		Object other$item = other.getItem();
		if (this$item == null ? other$item != null : !this$item.equals(other$item)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof SMWDataItem;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		Object $type = this.getType();
		result = result * PRIME + ($type == null ? 43 : $type.hashCode());
		Object $item = this.getItem();
		result = result * PRIME + ($item == null ? 43 : $item.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "SMWDataItem(type=" + this.getType() + ", item=" + this.getItem() + ")";
	}
}
