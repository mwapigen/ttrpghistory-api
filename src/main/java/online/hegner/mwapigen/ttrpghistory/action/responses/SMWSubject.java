package online.hegner.mwapigen.ttrpghistory.action.responses;

import java.util.HashSet;
import java.util.List;
import java.util.Objects;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageRef;
import tools.jackson.databind.JsonNode;

/**
 * A Semantic MediaWiki subject and its property data. Subobjects declared in the response's {@code
 * sobj} list are inlined as these values instead of leaving references to their subject ids in
 * {@code dataitem} entries.
 */
public class SMWSubject {
	private final PageRef subject;
	private final List<SMWPropertyData> data;

	public SMWSubject(PageRef subject, List<SMWPropertyData> data) {
		this.subject = Objects.requireNonNull(subject, "subject");
		this.data = List.copyOf(data);
	}

	/** Deserializes a serialized Semantic Media Wiki subject. */
	public static SMWSubject fromJson(Site site, JsonNode node) {
		var sobj = SmwbrowseResponse.collectSubobjects(node);
		return SmwbrowseResponse.fromSubjectNode(site, node, sobj, new HashSet<>());
	}

	public PageRef getSubject() {
		return this.subject;
	}

	public List<SMWPropertyData> getData() {
		return this.data;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof SMWSubject)) return false;
		SMWSubject other = (SMWSubject) o;
		if (!other.canEqual((Object) this)) return false;
		Object this$subject = this.getSubject();
		Object other$subject = other.getSubject();
		if (this$subject == null ? other$subject != null : !this$subject.equals(other$subject))
			return false;
		Object this$data = this.getData();
		Object other$data = other.getData();
		if (this$data == null ? other$data != null : !this$data.equals(other$data)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof SMWSubject;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		Object $subject = this.getSubject();
		result = result * PRIME + ($subject == null ? 43 : $subject.hashCode());
		Object $data = this.getData();
		result = result * PRIME + ($data == null ? 43 : $data.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "SMWSubject(subject=" + this.getSubject() + ", data=" + this.getData() + ")";
	}
}
