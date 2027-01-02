package online.hegner.mwapigen.ttrpghistory.action.common;

/** A generated enum-valued module parameter and its target module. */
public class Submodule<KEY extends Enum<?>, MODULE extends Module<?>> {
	private final KEY key;
	private final MODULE value;

	public Submodule(KEY key, MODULE value) {
		this.key = key;
		this.value = value;
	}

	public KEY getKey() {
		return this.key;
	}

	public MODULE getValue() {
		return this.value;
	}

	@Override
	public String toString() {
		return "Submodule(key=" + this.getKey() + ", value=" + this.getValue() + ")";
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Submodule)) return false;
		Submodule<?, ?> other = (Submodule<?, ?>) o;
		if (!other.canEqual((Object) this)) return false;
		Object this$key = this.getKey();
		Object other$key = other.getKey();
		if (this$key == null ? other$key != null : !this$key.equals(other$key)) return false;
		Object this$value = this.getValue();
		Object other$value = other.getValue();
		if (this$value == null ? other$value != null : !this$value.equals(other$value))
			return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Submodule;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		Object $key = this.getKey();
		result = result * PRIME + ($key == null ? 43 : $key.hashCode());
		Object $value = this.getValue();
		result = result * PRIME + ($value == null ? 43 : $value.hashCode());
		return result;
	}
}
