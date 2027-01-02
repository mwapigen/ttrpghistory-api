package online.hegner.mwapigen.ttrpghistory.action.responses;

import org.jspecify.annotations.Nullable;
import java.time.Instant;
import java.util.List;
import java.util.Map;
import com.fasterxml.jackson.annotation.JsonProperty;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageTitle;
import tools.jackson.databind.JsonNode;

/**
 * Image/file metadata, from {@code prop=imageinfo}, {@code prop=stashimageinfo} and the {@code
 * imageinfo} returned by {@code action=upload}. See <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiQueryImageInfo.php">includes/Api/ApiQueryImageInfo.php</a>.
 */
public class ImageInfo extends AnyJson {
	@Nullable private Instant timestamp;
	@Nullable private PageTitle canonicaltitle;
	@Nullable private String user;
	@Nullable private Long userid;
	@Nullable private String comment;
	@Nullable private String url;
	@Nullable private String descriptionurl;
	@Nullable private String descriptionshorturl;
	@Nullable private Long size;
	@Nullable private Integer width;
	@Nullable private Integer height;
	@Nullable private Integer bitdepth;
	@Nullable private String sha1;
	@Nullable private String mime;
	@Nullable private String mediatype;
	@Nullable private String archivename;
	@Nullable private Boolean badfile;
	@Nullable private Boolean filemissing;

	/** list of {{@code name}/{@code value}} entries; values may themselves be lists */
	@Nullable private List<Metadata> metadata;

	@Nullable private List<Metadata> commonmetadata;

	/** associative map keyed by extended-metadata name */
	@Nullable private ExtMetadata extmetadata;

	@Nullable private Map<Integer, ThumbUrl> thumburls;

	/** One metadata entry returned by {@code prop=imageinfo}. */
	public static class Metadata extends AnyJson {
		@Nullable private String name;
		@Nullable private JsonNode value;

		@Nullable
		public String getName() {
			return this.name;
		}

		@Nullable
		public JsonNode getValue() {
			return this.value;
		}

		public void setName(@Nullable String name) {
			this.name = name;
		}

		public void setValue(@Nullable JsonNode value) {
			this.value = value;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ImageInfo.Metadata)) return false;
			ImageInfo.Metadata other = (ImageInfo.Metadata) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$name = this.getName();
			Object other$name = other.getName();
			if (this$name == null ? other$name != null : !this$name.equals(other$name))
				return false;
			Object this$value = this.getValue();
			Object other$value = other.getValue();
			if (this$value == null ? other$value != null : !this$value.equals(other$value))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ImageInfo.Metadata;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $name = this.getName();
			result = result * PRIME + ($name == null ? 43 : $name.hashCode());
			Object $value = this.getValue();
			result = result * PRIME + ($value == null ? 43 : $value.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "ImageInfo.Metadata(super="
					+ super.toString()
					+ ", name="
					+ this.getName()
					+ ", value="
					+ this.getValue()
					+ ")";
		}
	}

	/**
	 * Extended metadata returned by {@code iiprop=extmetadata}. Common keys are typed; unknown keys
	 * remain available through {@link AnyJson#get(String)}.
	 */
	public static class ExtMetadata extends AnyJson {
		@JsonProperty("ImageDescription")
		@Nullable
		private ExtMetadataValue imageDescription;

		@JsonProperty("Artist")
		@Nullable
		private ExtMetadataValue artist;

		@JsonProperty("Credit")
		@Nullable
		private ExtMetadataValue credit;

		@JsonProperty("LicenseShortName")
		@Nullable
		private ExtMetadataValue licenseShortName;

		@JsonProperty("LicenseUrl")
		@Nullable
		private ExtMetadataValue licenseUrl;

		@JsonProperty("UsageTerms")
		@Nullable
		private ExtMetadataValue usageTerms;

		@JsonProperty("Copyrighted")
		@Nullable
		private ExtMetadataValue copyrighted;

		@JsonProperty("AttributionRequired")
		@Nullable
		private ExtMetadataValue attributionRequired;

		@JsonProperty("DateTimeOriginal")
		@Nullable
		private ExtMetadataValue dateTimeOriginal;

		@JsonProperty("Categories")
		@Nullable
		private ExtMetadataValue categories;

		@JsonProperty("ObjectName")
		@Nullable
		private ExtMetadataValue objectName;

		@JsonProperty("Restrictions")
		@Nullable
		private ExtMetadataValue restrictions;

		@Nullable
		public ExtMetadataValue getImageDescription() {
			return this.imageDescription;
		}

		@Nullable
		public ExtMetadataValue getArtist() {
			return this.artist;
		}

		@Nullable
		public ExtMetadataValue getCredit() {
			return this.credit;
		}

		@Nullable
		public ExtMetadataValue getLicenseShortName() {
			return this.licenseShortName;
		}

		@Nullable
		public ExtMetadataValue getLicenseUrl() {
			return this.licenseUrl;
		}

		@Nullable
		public ExtMetadataValue getUsageTerms() {
			return this.usageTerms;
		}

		@Nullable
		public ExtMetadataValue getCopyrighted() {
			return this.copyrighted;
		}

		@Nullable
		public ExtMetadataValue getAttributionRequired() {
			return this.attributionRequired;
		}

		@Nullable
		public ExtMetadataValue getDateTimeOriginal() {
			return this.dateTimeOriginal;
		}

		@Nullable
		public ExtMetadataValue getCategories() {
			return this.categories;
		}

		@Nullable
		public ExtMetadataValue getObjectName() {
			return this.objectName;
		}

		@Nullable
		public ExtMetadataValue getRestrictions() {
			return this.restrictions;
		}

		public void setImageDescription(@Nullable ExtMetadataValue imageDescription) {
			this.imageDescription = imageDescription;
		}

		public void setArtist(@Nullable ExtMetadataValue artist) {
			this.artist = artist;
		}

		public void setCredit(@Nullable ExtMetadataValue credit) {
			this.credit = credit;
		}

		public void setLicenseShortName(@Nullable ExtMetadataValue licenseShortName) {
			this.licenseShortName = licenseShortName;
		}

		public void setLicenseUrl(@Nullable ExtMetadataValue licenseUrl) {
			this.licenseUrl = licenseUrl;
		}

		public void setUsageTerms(@Nullable ExtMetadataValue usageTerms) {
			this.usageTerms = usageTerms;
		}

		public void setCopyrighted(@Nullable ExtMetadataValue copyrighted) {
			this.copyrighted = copyrighted;
		}

		public void setAttributionRequired(@Nullable ExtMetadataValue attributionRequired) {
			this.attributionRequired = attributionRequired;
		}

		public void setDateTimeOriginal(@Nullable ExtMetadataValue dateTimeOriginal) {
			this.dateTimeOriginal = dateTimeOriginal;
		}

		public void setCategories(@Nullable ExtMetadataValue categories) {
			this.categories = categories;
		}

		public void setObjectName(@Nullable ExtMetadataValue objectName) {
			this.objectName = objectName;
		}

		public void setRestrictions(@Nullable ExtMetadataValue restrictions) {
			this.restrictions = restrictions;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ImageInfo.ExtMetadata)) return false;
			ImageInfo.ExtMetadata other = (ImageInfo.ExtMetadata) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$imageDescription = this.getImageDescription();
			Object other$imageDescription = other.getImageDescription();
			if (this$imageDescription == null
					? other$imageDescription != null
					: !this$imageDescription.equals(other$imageDescription)) return false;
			Object this$artist = this.getArtist();
			Object other$artist = other.getArtist();
			if (this$artist == null ? other$artist != null : !this$artist.equals(other$artist))
				return false;
			Object this$credit = this.getCredit();
			Object other$credit = other.getCredit();
			if (this$credit == null ? other$credit != null : !this$credit.equals(other$credit))
				return false;
			Object this$licenseShortName = this.getLicenseShortName();
			Object other$licenseShortName = other.getLicenseShortName();
			if (this$licenseShortName == null
					? other$licenseShortName != null
					: !this$licenseShortName.equals(other$licenseShortName)) return false;
			Object this$licenseUrl = this.getLicenseUrl();
			Object other$licenseUrl = other.getLicenseUrl();
			if (this$licenseUrl == null
					? other$licenseUrl != null
					: !this$licenseUrl.equals(other$licenseUrl)) return false;
			Object this$usageTerms = this.getUsageTerms();
			Object other$usageTerms = other.getUsageTerms();
			if (this$usageTerms == null
					? other$usageTerms != null
					: !this$usageTerms.equals(other$usageTerms)) return false;
			Object this$copyrighted = this.getCopyrighted();
			Object other$copyrighted = other.getCopyrighted();
			if (this$copyrighted == null
					? other$copyrighted != null
					: !this$copyrighted.equals(other$copyrighted)) return false;
			Object this$attributionRequired = this.getAttributionRequired();
			Object other$attributionRequired = other.getAttributionRequired();
			if (this$attributionRequired == null
					? other$attributionRequired != null
					: !this$attributionRequired.equals(other$attributionRequired)) return false;
			Object this$dateTimeOriginal = this.getDateTimeOriginal();
			Object other$dateTimeOriginal = other.getDateTimeOriginal();
			if (this$dateTimeOriginal == null
					? other$dateTimeOriginal != null
					: !this$dateTimeOriginal.equals(other$dateTimeOriginal)) return false;
			Object this$categories = this.getCategories();
			Object other$categories = other.getCategories();
			if (this$categories == null
					? other$categories != null
					: !this$categories.equals(other$categories)) return false;
			Object this$objectName = this.getObjectName();
			Object other$objectName = other.getObjectName();
			if (this$objectName == null
					? other$objectName != null
					: !this$objectName.equals(other$objectName)) return false;
			Object this$restrictions = this.getRestrictions();
			Object other$restrictions = other.getRestrictions();
			if (this$restrictions == null
					? other$restrictions != null
					: !this$restrictions.equals(other$restrictions)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ImageInfo.ExtMetadata;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $imageDescription = this.getImageDescription();
			result =
					result * PRIME
							+ ($imageDescription == null ? 43 : $imageDescription.hashCode());
			Object $artist = this.getArtist();
			result = result * PRIME + ($artist == null ? 43 : $artist.hashCode());
			Object $credit = this.getCredit();
			result = result * PRIME + ($credit == null ? 43 : $credit.hashCode());
			Object $licenseShortName = this.getLicenseShortName();
			result =
					result * PRIME
							+ ($licenseShortName == null ? 43 : $licenseShortName.hashCode());
			Object $licenseUrl = this.getLicenseUrl();
			result = result * PRIME + ($licenseUrl == null ? 43 : $licenseUrl.hashCode());
			Object $usageTerms = this.getUsageTerms();
			result = result * PRIME + ($usageTerms == null ? 43 : $usageTerms.hashCode());
			Object $copyrighted = this.getCopyrighted();
			result = result * PRIME + ($copyrighted == null ? 43 : $copyrighted.hashCode());
			Object $attributionRequired = this.getAttributionRequired();
			result =
					result * PRIME
							+ ($attributionRequired == null ? 43 : $attributionRequired.hashCode());
			Object $dateTimeOriginal = this.getDateTimeOriginal();
			result =
					result * PRIME
							+ ($dateTimeOriginal == null ? 43 : $dateTimeOriginal.hashCode());
			Object $categories = this.getCategories();
			result = result * PRIME + ($categories == null ? 43 : $categories.hashCode());
			Object $objectName = this.getObjectName();
			result = result * PRIME + ($objectName == null ? 43 : $objectName.hashCode());
			Object $restrictions = this.getRestrictions();
			result = result * PRIME + ($restrictions == null ? 43 : $restrictions.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "ImageInfo.ExtMetadata(super="
					+ super.toString()
					+ ", imageDescription="
					+ this.getImageDescription()
					+ ", artist="
					+ this.getArtist()
					+ ", credit="
					+ this.getCredit()
					+ ", licenseShortName="
					+ this.getLicenseShortName()
					+ ", licenseUrl="
					+ this.getLicenseUrl()
					+ ", usageTerms="
					+ this.getUsageTerms()
					+ ", copyrighted="
					+ this.getCopyrighted()
					+ ", attributionRequired="
					+ this.getAttributionRequired()
					+ ", dateTimeOriginal="
					+ this.getDateTimeOriginal()
					+ ", categories="
					+ this.getCategories()
					+ ", objectName="
					+ this.getObjectName()
					+ ", restrictions="
					+ this.getRestrictions()
					+ ")";
		}
	}

	/** One extended metadata value and its source. */
	public static class ExtMetadataValue extends AnyJson {
		@Nullable private JsonNode value;
		@Nullable private String source;
		@Nullable private String hidden;

		@Nullable
		public JsonNode getValue() {
			return this.value;
		}

		@Nullable
		public String getSource() {
			return this.source;
		}

		@Nullable
		public String getHidden() {
			return this.hidden;
		}

		public void setValue(@Nullable JsonNode value) {
			this.value = value;
		}

		public void setSource(@Nullable String source) {
			this.source = source;
		}

		public void setHidden(@Nullable String hidden) {
			this.hidden = hidden;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ImageInfo.ExtMetadataValue)) return false;
			ImageInfo.ExtMetadataValue other = (ImageInfo.ExtMetadataValue) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$value = this.getValue();
			Object other$value = other.getValue();
			if (this$value == null ? other$value != null : !this$value.equals(other$value))
				return false;
			Object this$source = this.getSource();
			Object other$source = other.getSource();
			if (this$source == null ? other$source != null : !this$source.equals(other$source))
				return false;
			Object this$hidden = this.getHidden();
			Object other$hidden = other.getHidden();
			if (this$hidden == null ? other$hidden != null : !this$hidden.equals(other$hidden))
				return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ImageInfo.ExtMetadataValue;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $value = this.getValue();
			result = result * PRIME + ($value == null ? 43 : $value.hashCode());
			Object $source = this.getSource();
			result = result * PRIME + ($source == null ? 43 : $source.hashCode());
			Object $hidden = this.getHidden();
			result = result * PRIME + ($hidden == null ? 43 : $hidden.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "ImageInfo.ExtMetadataValue(super="
					+ super.toString()
					+ ", value="
					+ this.getValue()
					+ ", source="
					+ this.getSource()
					+ ", hidden="
					+ this.getHidden()
					+ ")";
		}
	}

	/** One thumbnail URL entry in {@code imageinfo.thumburls}. */
	public static class ThumbUrl extends AnyJson {
		@Nullable private String url;
		@Nullable private Integer width;
		@Nullable private Integer height;

		@Nullable
		public String getUrl() {
			return this.url;
		}

		@Nullable
		public Integer getWidth() {
			return this.width;
		}

		@Nullable
		public Integer getHeight() {
			return this.height;
		}

		public void setUrl(@Nullable String url) {
			this.url = url;
		}

		public void setWidth(@Nullable Integer width) {
			this.width = width;
		}

		public void setHeight(@Nullable Integer height) {
			this.height = height;
		}

		@Override
		public boolean equals(Object o) {
			if (o == this) return true;
			if (!(o instanceof ImageInfo.ThumbUrl)) return false;
			ImageInfo.ThumbUrl other = (ImageInfo.ThumbUrl) o;
			if (!other.canEqual((Object) this)) return false;
			if (!super.equals(o)) return false;
			Object this$width = this.getWidth();
			Object other$width = other.getWidth();
			if (this$width == null ? other$width != null : !this$width.equals(other$width))
				return false;
			Object this$height = this.getHeight();
			Object other$height = other.getHeight();
			if (this$height == null ? other$height != null : !this$height.equals(other$height))
				return false;
			Object this$url = this.getUrl();
			Object other$url = other.getUrl();
			if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
			return true;
		}

		protected boolean canEqual(Object other) {
			return other instanceof ImageInfo.ThumbUrl;
		}

		@Override
		public int hashCode() {
			int PRIME = 59;
			int result = super.hashCode();
			Object $width = this.getWidth();
			result = result * PRIME + ($width == null ? 43 : $width.hashCode());
			Object $height = this.getHeight();
			result = result * PRIME + ($height == null ? 43 : $height.hashCode());
			Object $url = this.getUrl();
			result = result * PRIME + ($url == null ? 43 : $url.hashCode());
			return result;
		}

		@Override
		public String toString() {
			return "ImageInfo.ThumbUrl(super="
					+ super.toString()
					+ ", url="
					+ this.getUrl()
					+ ", width="
					+ this.getWidth()
					+ ", height="
					+ this.getHeight()
					+ ")";
		}
	}

	@Nullable
	public Instant getTimestamp() {
		return this.timestamp;
	}

	@Nullable
	public PageTitle getCanonicaltitle() {
		return this.canonicaltitle;
	}

	@Nullable
	public String getUser() {
		return this.user;
	}

	@Nullable
	public Long getUserid() {
		return this.userid;
	}

	@Nullable
	public String getComment() {
		return this.comment;
	}

	@Nullable
	public String getUrl() {
		return this.url;
	}

	@Nullable
	public String getDescriptionurl() {
		return this.descriptionurl;
	}

	@Nullable
	public String getDescriptionshorturl() {
		return this.descriptionshorturl;
	}

	@Nullable
	public Long getSize() {
		return this.size;
	}

	@Nullable
	public Integer getWidth() {
		return this.width;
	}

	@Nullable
	public Integer getHeight() {
		return this.height;
	}

	@Nullable
	public Integer getBitdepth() {
		return this.bitdepth;
	}

	@Nullable
	public String getSha1() {
		return this.sha1;
	}

	@Nullable
	public String getMime() {
		return this.mime;
	}

	@Nullable
	public String getMediatype() {
		return this.mediatype;
	}

	@Nullable
	public String getArchivename() {
		return this.archivename;
	}

	@Nullable
	public Boolean getBadfile() {
		return this.badfile;
	}

	@Nullable
	public Boolean getFilemissing() {
		return this.filemissing;
	}

	/** list of {{@code name}/{@code value}} entries; values may themselves be lists */
	@Nullable
	public List<Metadata> getMetadata() {
		return this.metadata;
	}

	@Nullable
	public List<Metadata> getCommonmetadata() {
		return this.commonmetadata;
	}

	/** associative map keyed by extended-metadata name */
	@Nullable
	public ExtMetadata getExtmetadata() {
		return this.extmetadata;
	}

	@Nullable
	public Map<Integer, ThumbUrl> getThumburls() {
		return this.thumburls;
	}

	public void setTimestamp(@Nullable Instant timestamp) {
		this.timestamp = timestamp;
	}

	public void setCanonicaltitle(@Nullable PageTitle canonicaltitle) {
		this.canonicaltitle = canonicaltitle;
	}

	public void setUser(@Nullable String user) {
		this.user = user;
	}

	public void setUserid(@Nullable Long userid) {
		this.userid = userid;
	}

	public void setComment(@Nullable String comment) {
		this.comment = comment;
	}

	public void setUrl(@Nullable String url) {
		this.url = url;
	}

	public void setDescriptionurl(@Nullable String descriptionurl) {
		this.descriptionurl = descriptionurl;
	}

	public void setDescriptionshorturl(@Nullable String descriptionshorturl) {
		this.descriptionshorturl = descriptionshorturl;
	}

	public void setSize(@Nullable Long size) {
		this.size = size;
	}

	public void setWidth(@Nullable Integer width) {
		this.width = width;
	}

	public void setHeight(@Nullable Integer height) {
		this.height = height;
	}

	public void setBitdepth(@Nullable Integer bitdepth) {
		this.bitdepth = bitdepth;
	}

	public void setSha1(@Nullable String sha1) {
		this.sha1 = sha1;
	}

	public void setMime(@Nullable String mime) {
		this.mime = mime;
	}

	public void setMediatype(@Nullable String mediatype) {
		this.mediatype = mediatype;
	}

	public void setArchivename(@Nullable String archivename) {
		this.archivename = archivename;
	}

	public void setBadfile(@Nullable Boolean badfile) {
		this.badfile = badfile;
	}

	public void setFilemissing(@Nullable Boolean filemissing) {
		this.filemissing = filemissing;
	}

	/** list of {{@code name}/{@code value}} entries; values may themselves be lists */
	public void setMetadata(@Nullable List<Metadata> metadata) {
		this.metadata = metadata;
	}

	public void setCommonmetadata(@Nullable List<Metadata> commonmetadata) {
		this.commonmetadata = commonmetadata;
	}

	/** associative map keyed by extended-metadata name */
	public void setExtmetadata(@Nullable ExtMetadata extmetadata) {
		this.extmetadata = extmetadata;
	}

	public void setThumburls(@Nullable Map<Integer, ThumbUrl> thumburls) {
		this.thumburls = thumburls;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof ImageInfo)) return false;
		ImageInfo other = (ImageInfo) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$userid = this.getUserid();
		Object other$userid = other.getUserid();
		if (this$userid == null ? other$userid != null : !this$userid.equals(other$userid))
			return false;
		Object this$size = this.getSize();
		Object other$size = other.getSize();
		if (this$size == null ? other$size != null : !this$size.equals(other$size)) return false;
		Object this$width = this.getWidth();
		Object other$width = other.getWidth();
		if (this$width == null ? other$width != null : !this$width.equals(other$width))
			return false;
		Object this$height = this.getHeight();
		Object other$height = other.getHeight();
		if (this$height == null ? other$height != null : !this$height.equals(other$height))
			return false;
		Object this$bitdepth = this.getBitdepth();
		Object other$bitdepth = other.getBitdepth();
		if (this$bitdepth == null ? other$bitdepth != null : !this$bitdepth.equals(other$bitdepth))
			return false;
		Object this$badfile = this.getBadfile();
		Object other$badfile = other.getBadfile();
		if (this$badfile == null ? other$badfile != null : !this$badfile.equals(other$badfile))
			return false;
		Object this$filemissing = this.getFilemissing();
		Object other$filemissing = other.getFilemissing();
		if (this$filemissing == null
				? other$filemissing != null
				: !this$filemissing.equals(other$filemissing)) return false;
		Object this$timestamp = this.getTimestamp();
		Object other$timestamp = other.getTimestamp();
		if (this$timestamp == null
				? other$timestamp != null
				: !this$timestamp.equals(other$timestamp)) return false;
		Object this$canonicaltitle = this.getCanonicaltitle();
		Object other$canonicaltitle = other.getCanonicaltitle();
		if (this$canonicaltitle == null
				? other$canonicaltitle != null
				: !this$canonicaltitle.equals(other$canonicaltitle)) return false;
		Object this$user = this.getUser();
		Object other$user = other.getUser();
		if (this$user == null ? other$user != null : !this$user.equals(other$user)) return false;
		Object this$comment = this.getComment();
		Object other$comment = other.getComment();
		if (this$comment == null ? other$comment != null : !this$comment.equals(other$comment))
			return false;
		Object this$url = this.getUrl();
		Object other$url = other.getUrl();
		if (this$url == null ? other$url != null : !this$url.equals(other$url)) return false;
		Object this$descriptionurl = this.getDescriptionurl();
		Object other$descriptionurl = other.getDescriptionurl();
		if (this$descriptionurl == null
				? other$descriptionurl != null
				: !this$descriptionurl.equals(other$descriptionurl)) return false;
		Object this$descriptionshorturl = this.getDescriptionshorturl();
		Object other$descriptionshorturl = other.getDescriptionshorturl();
		if (this$descriptionshorturl == null
				? other$descriptionshorturl != null
				: !this$descriptionshorturl.equals(other$descriptionshorturl)) return false;
		Object this$sha1 = this.getSha1();
		Object other$sha1 = other.getSha1();
		if (this$sha1 == null ? other$sha1 != null : !this$sha1.equals(other$sha1)) return false;
		Object this$mime = this.getMime();
		Object other$mime = other.getMime();
		if (this$mime == null ? other$mime != null : !this$mime.equals(other$mime)) return false;
		Object this$mediatype = this.getMediatype();
		Object other$mediatype = other.getMediatype();
		if (this$mediatype == null
				? other$mediatype != null
				: !this$mediatype.equals(other$mediatype)) return false;
		Object this$archivename = this.getArchivename();
		Object other$archivename = other.getArchivename();
		if (this$archivename == null
				? other$archivename != null
				: !this$archivename.equals(other$archivename)) return false;
		Object this$metadata = this.getMetadata();
		Object other$metadata = other.getMetadata();
		if (this$metadata == null ? other$metadata != null : !this$metadata.equals(other$metadata))
			return false;
		Object this$commonmetadata = this.getCommonmetadata();
		Object other$commonmetadata = other.getCommonmetadata();
		if (this$commonmetadata == null
				? other$commonmetadata != null
				: !this$commonmetadata.equals(other$commonmetadata)) return false;
		Object this$extmetadata = this.getExtmetadata();
		Object other$extmetadata = other.getExtmetadata();
		if (this$extmetadata == null
				? other$extmetadata != null
				: !this$extmetadata.equals(other$extmetadata)) return false;
		Object this$thumburls = this.getThumburls();
		Object other$thumburls = other.getThumburls();
		if (this$thumburls == null
				? other$thumburls != null
				: !this$thumburls.equals(other$thumburls)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof ImageInfo;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $userid = this.getUserid();
		result = result * PRIME + ($userid == null ? 43 : $userid.hashCode());
		Object $size = this.getSize();
		result = result * PRIME + ($size == null ? 43 : $size.hashCode());
		Object $width = this.getWidth();
		result = result * PRIME + ($width == null ? 43 : $width.hashCode());
		Object $height = this.getHeight();
		result = result * PRIME + ($height == null ? 43 : $height.hashCode());
		Object $bitdepth = this.getBitdepth();
		result = result * PRIME + ($bitdepth == null ? 43 : $bitdepth.hashCode());
		Object $badfile = this.getBadfile();
		result = result * PRIME + ($badfile == null ? 43 : $badfile.hashCode());
		Object $filemissing = this.getFilemissing();
		result = result * PRIME + ($filemissing == null ? 43 : $filemissing.hashCode());
		Object $timestamp = this.getTimestamp();
		result = result * PRIME + ($timestamp == null ? 43 : $timestamp.hashCode());
		Object $canonicaltitle = this.getCanonicaltitle();
		result = result * PRIME + ($canonicaltitle == null ? 43 : $canonicaltitle.hashCode());
		Object $user = this.getUser();
		result = result * PRIME + ($user == null ? 43 : $user.hashCode());
		Object $comment = this.getComment();
		result = result * PRIME + ($comment == null ? 43 : $comment.hashCode());
		Object $url = this.getUrl();
		result = result * PRIME + ($url == null ? 43 : $url.hashCode());
		Object $descriptionurl = this.getDescriptionurl();
		result = result * PRIME + ($descriptionurl == null ? 43 : $descriptionurl.hashCode());
		Object $descriptionshorturl = this.getDescriptionshorturl();
		result =
				result * PRIME
						+ ($descriptionshorturl == null ? 43 : $descriptionshorturl.hashCode());
		Object $sha1 = this.getSha1();
		result = result * PRIME + ($sha1 == null ? 43 : $sha1.hashCode());
		Object $mime = this.getMime();
		result = result * PRIME + ($mime == null ? 43 : $mime.hashCode());
		Object $mediatype = this.getMediatype();
		result = result * PRIME + ($mediatype == null ? 43 : $mediatype.hashCode());
		Object $archivename = this.getArchivename();
		result = result * PRIME + ($archivename == null ? 43 : $archivename.hashCode());
		Object $metadata = this.getMetadata();
		result = result * PRIME + ($metadata == null ? 43 : $metadata.hashCode());
		Object $commonmetadata = this.getCommonmetadata();
		result = result * PRIME + ($commonmetadata == null ? 43 : $commonmetadata.hashCode());
		Object $extmetadata = this.getExtmetadata();
		result = result * PRIME + ($extmetadata == null ? 43 : $extmetadata.hashCode());
		Object $thumburls = this.getThumburls();
		result = result * PRIME + ($thumburls == null ? 43 : $thumburls.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "ImageInfo(super="
				+ super.toString()
				+ ", timestamp="
				+ this.getTimestamp()
				+ ", canonicaltitle="
				+ this.getCanonicaltitle()
				+ ", user="
				+ this.getUser()
				+ ", userid="
				+ this.getUserid()
				+ ", comment="
				+ this.getComment()
				+ ", url="
				+ this.getUrl()
				+ ", descriptionurl="
				+ this.getDescriptionurl()
				+ ", descriptionshorturl="
				+ this.getDescriptionshorturl()
				+ ", size="
				+ this.getSize()
				+ ", width="
				+ this.getWidth()
				+ ", height="
				+ this.getHeight()
				+ ", bitdepth="
				+ this.getBitdepth()
				+ ", sha1="
				+ this.getSha1()
				+ ", mime="
				+ this.getMime()
				+ ", mediatype="
				+ this.getMediatype()
				+ ", archivename="
				+ this.getArchivename()
				+ ", badfile="
				+ this.getBadfile()
				+ ", filemissing="
				+ this.getFilemissing()
				+ ", metadata="
				+ this.getMetadata()
				+ ", commonmetadata="
				+ this.getCommonmetadata()
				+ ", extmetadata="
				+ this.getExtmetadata()
				+ ", thumburls="
				+ this.getThumburls()
				+ ")";
	}
}
