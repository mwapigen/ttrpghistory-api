package online.hegner.mwapigen.ttrpghistory.action.responses;

import java.util.ArrayList;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonValue;
import org.jspecify.annotations.Nullable;

/**
 * All values of one property of a Semantic MediaWiki subject, together with the property direction
 * ({@code direct} or {@code inverse}).
 */
public class SMWPropertyData {
	/**
	 * Whether the property points from the subject to its values or from referencing subjects to
	 * this subject.
	 */
	public enum Direction {
		DIRECT("direct"),
		INVERSE("inverse");
		private final String jsonValue;

		Direction(String jsonValue) {
			this.jsonValue = jsonValue;
		}

		@JsonValue
		public String getJsonValue() {
			return jsonValue;
		}

		@JsonCreator
		public static Direction fromJson(@Nullable String value) {
			if (value != null) {
				for (var direction : values())
					if (direction.jsonValue.equalsIgnoreCase(value)) return direction;
			}
			throw new IllegalArgumentException(
					"Invalid Semantic MediaWiki property direction: " + value);
		}
	}

	private String property = "";

	@JsonProperty("dataitem")
	private List<SMWDataItem> dataItems = new ArrayList<>();

	private Direction direction = Direction.DIRECT;

	public SMWPropertyData() {}

	public SMWPropertyData(String property, List<SMWDataItem> dataItems, Direction direction) {
		this.property = property;
		this.dataItems = List.copyOf(dataItems);
		this.direction = direction;
	}

	/** Convenience alias matching the JSON field name. */
	@JsonIgnore
	public List<SMWDataItem> getDataitem() {
		return dataItems;
	}

	public String getProperty() {
		return this.property;
	}

	public List<SMWDataItem> getDataItems() {
		return this.dataItems;
	}

	public Direction getDirection() {
		return this.direction;
	}

	public void setProperty(String property) {
		this.property = property;
	}

	public void setDataItems(List<SMWDataItem> dataItems) {
		this.dataItems = dataItems;
	}

	public void setDirection(Direction direction) {
		this.direction = direction;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof SMWPropertyData)) return false;
		SMWPropertyData other = (SMWPropertyData) o;
		if (!other.canEqual((Object) this)) return false;
		Object this$property = this.getProperty();
		Object other$property = other.getProperty();
		if (this$property == null ? other$property != null : !this$property.equals(other$property))
			return false;
		Object this$dataItems = this.getDataItems();
		Object other$dataItems = other.getDataItems();
		if (this$dataItems == null
				? other$dataItems != null
				: !this$dataItems.equals(other$dataItems)) return false;
		Object this$direction = this.getDirection();
		Object other$direction = other.getDirection();
		if (this$direction == null
				? other$direction != null
				: !this$direction.equals(other$direction)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof SMWPropertyData;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		Object $property = this.getProperty();
		result = result * PRIME + ($property == null ? 43 : $property.hashCode());
		Object $dataItems = this.getDataItems();
		result = result * PRIME + ($dataItems == null ? 43 : $dataItems.hashCode());
		Object $direction = this.getDirection();
		result = result * PRIME + ($direction == null ? 43 : $direction.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "SMWPropertyData(property="
				+ this.getProperty()
				+ ", dataItems="
				+ this.getDataItems()
				+ ", direction="
				+ this.getDirection()
				+ ")";
	}
}
