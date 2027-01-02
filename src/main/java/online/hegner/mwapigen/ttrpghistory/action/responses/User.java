package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import tools.jackson.databind.JsonNode;

/**
 * One user from {@code list=allusers}, {@code list=users} or {@code prop=revisions}/{@code
 * list=recentchanges} user data. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryAllUsers.php">includes/Api/ApiQueryAllUsers.php</a>.
 */
public class User extends AnyJson {
	@Nullable private Long userid;
	@Nullable private String name;
	@Nullable private List<String> groups;
	@Nullable private List<String> implicitgroups;
	@Nullable private Long editcount;
	@Nullable private Instant registration;
	@Nullable private Boolean missing;
	@Nullable private Boolean invalid;
	@Nullable private Boolean locked;
	@Nullable private JsonNode blockinfo;

	@Nullable
	public Long getUserid() {
		return this.userid;
	}

	@Nullable
	public String getName() {
		return this.name;
	}

	@Nullable
	public List<String> getGroups() {
		return this.groups;
	}

	@Nullable
	public List<String> getImplicitgroups() {
		return this.implicitgroups;
	}

	@Nullable
	public Long getEditcount() {
		return this.editcount;
	}

	@Nullable
	public Instant getRegistration() {
		return this.registration;
	}

	@Nullable
	public Boolean getMissing() {
		return this.missing;
	}

	@Nullable
	public Boolean getInvalid() {
		return this.invalid;
	}

	@Nullable
	public Boolean getLocked() {
		return this.locked;
	}

	@Nullable
	public JsonNode getBlockinfo() {
		return this.blockinfo;
	}

	public void setUserid(@Nullable Long userid) {
		this.userid = userid;
	}

	public void setName(@Nullable String name) {
		this.name = name;
	}

	public void setGroups(@Nullable List<String> groups) {
		this.groups = groups;
	}

	public void setImplicitgroups(@Nullable List<String> implicitgroups) {
		this.implicitgroups = implicitgroups;
	}

	public void setEditcount(@Nullable Long editcount) {
		this.editcount = editcount;
	}

	public void setRegistration(@Nullable Instant registration) {
		this.registration = registration;
	}

	public void setMissing(@Nullable Boolean missing) {
		this.missing = missing;
	}

	public void setInvalid(@Nullable Boolean invalid) {
		this.invalid = invalid;
	}

	public void setLocked(@Nullable Boolean locked) {
		this.locked = locked;
	}

	public void setBlockinfo(@Nullable JsonNode blockinfo) {
		this.blockinfo = blockinfo;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof User)) return false;
		User other = (User) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$editcount = this.getEditcount();
		Object other$editcount = other.getEditcount();
		if (this$editcount == null
				? other$editcount != null
				: !this$editcount.equals(other$editcount)) return false;
		Object this$missing = this.getMissing();
		Object other$missing = other.getMissing();
		if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
			return false;
		Object this$invalid = this.getInvalid();
		Object other$invalid = other.getInvalid();
		if (this$invalid == null ? other$invalid != null : !this$invalid.equals(other$invalid))
			return false;
		Object this$locked = this.getLocked();
		Object other$locked = other.getLocked();
		if (this$locked == null ? other$locked != null : !this$locked.equals(other$locked))
			return false;
		Object this$name = this.getName();
		Object other$name = other.getName();
		if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
		Object this$groups = this.getGroups();
		Object other$groups = other.getGroups();
		if (this$groups == null ? other$groups != null : !this$groups.equals(other$groups))
			return false;
		Object this$implicitgroups = this.getImplicitgroups();
		Object other$implicitgroups = other.getImplicitgroups();
		if (this$implicitgroups == null
				? other$implicitgroups != null
				: !this$implicitgroups.equals(other$implicitgroups)) return false;
		Object this$registration = this.getRegistration();
		Object other$registration = other.getRegistration();
		if (this$registration == null
				? other$registration != null
				: !this$registration.equals(other$registration)) return false;
		Object this$blockinfo = this.getBlockinfo();
		Object other$blockinfo = other.getBlockinfo();
		if (this$blockinfo == null
				? other$blockinfo != null
				: !this$blockinfo.equals(other$blockinfo)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof User;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $editcount = this.getEditcount();
		result = result * PRIME + ($editcount == null ? 43 : $editcount.hashCode());
		Object $missing = this.getMissing();
		result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
		Object $invalid = this.getInvalid();
		result = result * PRIME + ($invalid == null ? 43 : $invalid.hashCode());
		Object $locked = this.getLocked();
		result = result * PRIME + ($locked == null ? 43 : $locked.hashCode());
		Object $name = this.getName();
		result = result * PRIME + ($name == null ? 43 : $name.hashCode());
		Object $groups = this.getGroups();
		result = result * PRIME + ($groups == null ? 43 : $groups.hashCode());
		Object $implicitgroups = this.getImplicitgroups();
		result = result * PRIME + ($implicitgroups == null ? 43 : $implicitgroups.hashCode());
		Object $registration = this.getRegistration();
		result = result * PRIME + ($registration == null ? 43 : $registration.hashCode());
		Object $blockinfo = this.getBlockinfo();
		result = result * PRIME + ($blockinfo == null ? 43 : $blockinfo.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "User(super="
				+ super.toString()
				+ ", userid="
				+ this.getUserid()
				+ ", name="
				+ this.getName()
				+ ", groups="
				+ this.getGroups()
				+ ", implicitgroups="
				+ this.getImplicitgroups()
				+ ", editcount="
				+ this.getEditcount()
				+ ", registration="
				+ this.getRegistration()
				+ ", missing="
				+ this.getMissing()
				+ ", invalid="
				+ this.getInvalid()
				+ ", locked="
				+ this.getLocked()
				+ ", blockinfo="
				+ this.getBlockinfo()
				+ ")";
	}
}
