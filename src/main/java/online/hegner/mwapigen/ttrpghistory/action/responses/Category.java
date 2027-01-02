package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;

/**
 * One category entry of {@code prop=categories}; see <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryCategories.php">includes/Api/ApiQueryCategories.php</a>.
 * The {@code title} field (with the category namespace prefix) is unwrapped into {@link #page};
 * parse categories are a different shape and live in {@link ParseResponse}.
 */
public class Category extends AnyJson {
	@JsonProperty("title")
	private PageTitle page;

	@Nullable private NS ns;

	/** hex-encoded binary sort key */
	@Nullable private String sortkey;

	@Nullable private String sortkeyprefix;
	@Nullable private Instant timestamp;
	@Nullable private Boolean hidden;
	@Nullable private Boolean missing;
	@Nullable private Boolean known;

	/** Returns the referenced page. */
	@JsonIgnore
	public PageTitle getPage() {
		return page;
	}

	/** Sets the referenced page. */
	public void setPage(PageTitle page) {
		this.page = page;
	}

	@Nullable
	public NS getNs() {
		return this.ns;
	}

	/** hex-encoded binary sort key */
	@Nullable
	public String getSortkey() {
		return this.sortkey;
	}

	@Nullable
	public String getSortkeyprefix() {
		return this.sortkeyprefix;
	}

	@Nullable
	public Instant getTimestamp() {
		return this.timestamp;
	}

	@Nullable
	public Boolean getHidden() {
		return this.hidden;
	}

	@Nullable
	public Boolean getMissing() {
		return this.missing;
	}

	@Nullable
	public Boolean getKnown() {
		return this.known;
	}

	public void setNs(@Nullable NS ns) {
		this.ns = ns;
	}

	/** hex-encoded binary sort key */
	public void setSortkey(@Nullable String sortkey) {
		this.sortkey = sortkey;
	}

	public void setSortkeyprefix(@Nullable String sortkeyprefix) {
		this.sortkeyprefix = sortkeyprefix;
	}

	public void setTimestamp(@Nullable Instant timestamp) {
		this.timestamp = timestamp;
	}

	public void setHidden(@Nullable Boolean hidden) {
		this.hidden = hidden;
	}

	public void setMissing(@Nullable Boolean missing) {
		this.missing = missing;
	}

	public void setKnown(@Nullable Boolean known) {
		this.known = known;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof Category)) return false;
		Category other = (Category) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$hidden = this.getHidden();
		Object other$hidden = other.getHidden();
		if (this$hidden == null ? other$hidden != null : !this$hidden.equals(other$hidden))
			return false;
		Object this$missing = this.getMissing();
		Object other$missing = other.getMissing();
		if (this$missing == null ? other$missing != null : !this$missing.equals(other$missing))
			return false;
		Object this$known = this.getKnown();
		Object other$known = other.getKnown();
		if (this$known == null ? other$known != null : !this$known.equals(other$known))
			return false;
		Object this$page = this.getPage();
		Object other$page = other.getPage();
		if (this$page == null ? other$page != null : !this$page.equals(other$page)) return false;
		Object this$ns = this.getNs();
		Object other$ns = other.getNs();
		if (this$ns == null ? other$ns != null : !this$ns.equals(other$ns)) return false;
		Object this$sortkey = this.getSortkey();
		Object other$sortkey = other.getSortkey();
		if (this$sortkey == null ? other$sortkey != null : !this$sortkey.equals(other$sortkey))
			return false;
		Object this$sortkeyprefix = this.getSortkeyprefix();
		Object other$sortkeyprefix = other.getSortkeyprefix();
		if (this$sortkeyprefix == null
				? other$sortkeyprefix != null
				: !this$sortkeyprefix.equals(other$sortkeyprefix)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof Category;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $hidden = this.getHidden();
		result = result * PRIME + ($hidden == null ? 43 : $hidden.hashCode());
		Object $missing = this.getMissing();
		result = result * PRIME + ($missing == null ? 43 : $missing.hashCode());
		Object $known = this.getKnown();
		result = result * PRIME + ($known == null ? 43 : $known.hashCode());
		Object $page = this.getPage();
		result = result * PRIME + ($page == null ? 43 : $page.hashCode());
		Object $ns = this.getNs();
		result = result * PRIME + ($ns == null ? 43 : $ns.hashCode());
		Object $sortkey = this.getSortkey();
		result = result * PRIME + ($sortkey == null ? 43 : $sortkey.hashCode());
		Object $sortkeyprefix = this.getSortkeyprefix();
		result = result * PRIME + ($sortkeyprefix == null ? 43 : $sortkeyprefix.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "Category(super="
				+ super.toString()
				+ ", page="
				+ this.getPage()
				+ ", ns="
				+ this.getNs()
				+ ", sortkey="
				+ this.getSortkey()
				+ ", sortkeyprefix="
				+ this.getSortkeyprefix()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", hidden="
				+ this.getHidden()
				+ ", missing="
				+ this.getMissing()
				+ ", known="
				+ this.getKnown()
				+ ")";
	}
}
