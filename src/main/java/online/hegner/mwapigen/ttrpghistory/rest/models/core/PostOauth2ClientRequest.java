package online.hegner.mwapigen.ttrpghistory.rest.models.core;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.common.AnyJson;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class PostOauth2ClientRequest extends AnyJson {
	@JsonProperty("callback_is_prefix")
	@Nullable
	private Boolean callbackIsPrefix;

	@JsonProperty("callback_url")
	@Nullable
	private String callbackUrl;

	private String description;
	private String email;

	@JsonProperty("grant_types")
	private String grantTypes;

	@JsonProperty("is_confidential")
	private Boolean isConfidential;

	private String name;

	@JsonProperty("owner_only")
	@Nullable
	private Boolean ownerOnly;

	private String scopes;
	@Nullable private String version;
	@Nullable private String wiki;

	@Nullable
	public Boolean getCallbackIsPrefix() {
		return this.callbackIsPrefix;
	}

	@Nullable
	public String getCallbackUrl() {
		return this.callbackUrl;
	}

	public String getDescription() {
		return this.description;
	}

	public String getEmail() {
		return this.email;
	}

	public String getGrantTypes() {
		return this.grantTypes;
	}

	public Boolean getIsConfidential() {
		return this.isConfidential;
	}

	public String getName() {
		return this.name;
	}

	@Nullable
	public Boolean getOwnerOnly() {
		return this.ownerOnly;
	}

	public String getScopes() {
		return this.scopes;
	}

	@Nullable
	public String getVersion() {
		return this.version;
	}

	@Nullable
	public String getWiki() {
		return this.wiki;
	}

	public void setCallbackIsPrefix(@Nullable Boolean callbackIsPrefix) {
		this.callbackIsPrefix = callbackIsPrefix;
	}

	public void setCallbackUrl(@Nullable String callbackUrl) {
		this.callbackUrl = callbackUrl;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public void setGrantTypes(String grantTypes) {
		this.grantTypes = grantTypes;
	}

	public void setIsConfidential(Boolean isConfidential) {
		this.isConfidential = isConfidential;
	}

	public void setName(String name) {
		this.name = name;
	}

	public void setOwnerOnly(@Nullable Boolean ownerOnly) {
		this.ownerOnly = ownerOnly;
	}

	public void setScopes(String scopes) {
		this.scopes = scopes;
	}

	public void setVersion(@Nullable String version) {
		this.version = version;
	}

	public void setWiki(@Nullable String wiki) {
		this.wiki = wiki;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof PostOauth2ClientRequest)) return false;
		PostOauth2ClientRequest other = (PostOauth2ClientRequest) o;
		if (!other.canEqual((Object) this)) return false;
		if (!super.equals(o)) return false;
		Object this$callbackIsPrefix = this.getCallbackIsPrefix();
		Object other$callbackIsPrefix = other.getCallbackIsPrefix();
		if (this$callbackIsPrefix == null
				? other$callbackIsPrefix != null
				: !this$callbackIsPrefix.equals(other$callbackIsPrefix)) return false;
		Object this$isConfidential = this.getIsConfidential();
		Object other$isConfidential = other.getIsConfidential();
		if (this$isConfidential == null
				? other$isConfidential != null
				: !this$isConfidential.equals(other$isConfidential)) return false;
		Object this$ownerOnly = this.getOwnerOnly();
		Object other$ownerOnly = other.getOwnerOnly();
		if (this$ownerOnly == null
				? other$ownerOnly != null
				: !this$ownerOnly.equals(other$ownerOnly)) return false;
		Object this$callbackUrl = this.getCallbackUrl();
		Object other$callbackUrl = other.getCallbackUrl();
		if (this$callbackUrl == null
				? other$callbackUrl != null
				: !this$callbackUrl.equals(other$callbackUrl)) return false;
		Object this$description = this.getDescription();
		Object other$description = other.getDescription();
		if (this$description == null
				? other$description != null
				: !this$description.equals(other$description)) return false;
		Object this$email = this.getEmail();
		Object other$email = other.getEmail();
		if (this$email == null ? other$email != null : !this$email.equals(other$email))
			return false;
		Object this$grantTypes = this.getGrantTypes();
		Object other$grantTypes = other.getGrantTypes();
		if (this$grantTypes == null
				? other$grantTypes != null
				: !this$grantTypes.equals(other$grantTypes)) return false;
		Object this$name = this.getName();
		Object other$name = other.getName();
		if (this$name == null ? other$name != null : !this$name.equals(other$name)) return false;
		Object this$scopes = this.getScopes();
		Object other$scopes = other.getScopes();
		if (this$scopes == null ? other$scopes != null : !this$scopes.equals(other$scopes))
			return false;
		Object this$version = this.getVersion();
		Object other$version = other.getVersion();
		if (this$version == null ? other$version != null : !this$version.equals(other$version))
			return false;
		Object this$wiki = this.getWiki();
		Object other$wiki = other.getWiki();
		if (this$wiki == null ? other$wiki != null : !this$wiki.equals(other$wiki)) return false;
		return true;
	}

	protected boolean canEqual(Object other) {
		return other instanceof PostOauth2ClientRequest;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = super.hashCode();
		Object $callbackIsPrefix = this.getCallbackIsPrefix();
		result = result * PRIME + ($callbackIsPrefix == null ? 43 : $callbackIsPrefix.hashCode());
		Object $isConfidential = this.getIsConfidential();
		result = result * PRIME + ($isConfidential == null ? 43 : $isConfidential.hashCode());
		Object $ownerOnly = this.getOwnerOnly();
		result = result * PRIME + ($ownerOnly == null ? 43 : $ownerOnly.hashCode());
		Object $callbackUrl = this.getCallbackUrl();
		result = result * PRIME + ($callbackUrl == null ? 43 : $callbackUrl.hashCode());
		Object $description = this.getDescription();
		result = result * PRIME + ($description == null ? 43 : $description.hashCode());
		Object $email = this.getEmail();
		result = result * PRIME + ($email == null ? 43 : $email.hashCode());
		Object $grantTypes = this.getGrantTypes();
		result = result * PRIME + ($grantTypes == null ? 43 : $grantTypes.hashCode());
		Object $name = this.getName();
		result = result * PRIME + ($name == null ? 43 : $name.hashCode());
		Object $scopes = this.getScopes();
		result = result * PRIME + ($scopes == null ? 43 : $scopes.hashCode());
		Object $version = this.getVersion();
		result = result * PRIME + ($version == null ? 43 : $version.hashCode());
		Object $wiki = this.getWiki();
		result = result * PRIME + ($wiki == null ? 43 : $wiki.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "PostOauth2ClientRequest(super="
				+ super.toString()
				+ ", callbackIsPrefix="
				+ this.getCallbackIsPrefix()
				+ ", callbackUrl="
				+ this.getCallbackUrl()
				+ ", description="
				+ this.getDescription()
				+ ", email="
				+ this.getEmail()
				+ ", grantTypes="
				+ this.getGrantTypes()
				+ ", isConfidential="
				+ this.getIsConfidential()
				+ ", name="
				+ this.getName()
				+ ", ownerOnly="
				+ this.getOwnerOnly()
				+ ", scopes="
				+ this.getScopes()
				+ ", version="
				+ this.getVersion()
				+ ", wiki="
				+ this.getWiki()
				+ ")";
	}
}
