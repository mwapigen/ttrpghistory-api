package online.hegner.mwapigen.ttrpghistory.rest.models.common;

import com.fasterxml.jackson.annotation.JsonInclude;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

/** Information about the user who uploaded the file */
@JsonInclude(JsonInclude.Include.NON_NULL)
public class User extends AnyJson {
	/** User identifier */
	private Long id;

	/** Username */
	private String name;

	/** User identifier */
	public Long getId() {
		return this.id;
	}

	/** Username */
	public String getName() {
		return this.name;
	}

	/** User identifier */
	public void setId(Long id) {
		this.id = id;
	}

	/** Username */
	public void setName(String name) {
		this.name = name;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof User)) return false;
		User other = (User) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$id = this.getId();
		Object other$id = other.getId();
		if (this$id == null ? other$id != null : !this$id.equals(other$id)) return false;
		Object this$name = this.getName();
		Object other$name = other.getName();
		if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof User;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $id = this.getId();
		result = result * PRIME + ($id == null ? 43 : $id.hashCode());
		Object $name = this.getName();
		result = result * PRIME + ($name == null ? 43 : $name.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "User(super="
				+ super.toString()
				+ ", id="
				+ this.getId()
				+ ", name="
				+ this.getName()
				+ ")";
	}
}
