package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.stream.Collectors;
import lombok.NonNull;
import org.apache.hc.core5.http.io.support.ClassicRequestBuilder;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.NS;
import online.hegner.mwapigen.ttrpghistory.common.UserGroup;
import online.hegner.mwapigen.ttrpghistory.common.pageref.MWRef;
import online.hegner.mwapigen.ttrpghistory.common.pageref.PageId;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ImagerotateGenerator;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ImagerotateGenerator.ImagerotateGeneratorModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ImagerotateGenerator.ImagerotateGeneratorSubmodule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.ImagerotateRotation;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Rotate one or more images.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imagerotate">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Imagerotate</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiImageRotate.php">includes/Api/ApiImageRotate.php</a>
 */
public class Imagerotate
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param rotation Degrees to rotate image clockwise.
	 */
	public static Imagerotate create(@NonNull ImagerotateRotation rotation) {
		return new Imagerotate(rotation);
	}

	private Imagerotate(@NonNull ImagerotateRotation rotation) {
		this.rotation = rotation;
	}

	private @Nullable Boolean converttitles;
	private @Nullable ImagerotateGeneratorSubmodule generator;
	private @Nullable List<Long> pageids;
	private @Nullable Boolean redirects;
	private @Nullable List<Long> revids;
	private ImagerotateRotation rotation;
	private @Nullable List<String> tags;
	private @Nullable List<String> titles;
	private @Nullable String token;

	public Imagerotate converttitles(Boolean converttitles) {
		this.converttitles = converttitles;
		return this;
	}

	public @Nullable Boolean getConverttitles() {
		return this.converttitles;
	}

	public Imagerotate generator(ImagerotateGeneratorModule<?> generator) {
		this.generator = ImagerotateGenerator.createSubmodule(generator);
		return this;
	}

	public @Nullable ImagerotateGeneratorSubmodule getGenerator() {
		return this.generator;
	}

	public Imagerotate pageids(Long pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public Imagerotate pageids(Long... pageids) {
		this.pageids = List.of(pageids);
		return this;
	}

	public @Nullable List<Long> getPageids() {
		return this.pageids;
	}

	public Imagerotate redirects(Boolean redirects) {
		this.redirects = redirects;
		return this;
	}

	public @Nullable Boolean getRedirects() {
		return this.redirects;
	}

	public Imagerotate revids(Long revids) {
		this.revids = List.of(revids);
		return this;
	}

	public Imagerotate revids(Long... revids) {
		this.revids = List.of(revids);
		return this;
	}

	public @Nullable List<Long> getRevids() {
		return this.revids;
	}

	/** Degrees to rotate image clockwise. */
	public ImagerotateRotation getRotation() {
		return this.rotation;
	}

	/** Tags to apply to the entry in the upload log. */
	public Imagerotate tags(String tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the entry in the upload log. */
	public Imagerotate tags(String... tags) {
		this.tags = List.of(tags);
		return this;
	}

	/** Tags to apply to the entry in the upload log. */
	public @Nullable List<String> getTags() {
		return this.tags;
	}

	public Imagerotate titles(String titles) {
		this.titles = List.of(titles);
		return this;
	}

	public Imagerotate titles(String... titles) {
		this.titles = List.of(titles);
		return this;
	}

	public @Nullable List<String> getTitles() {
		return this.titles;
	}

	public Imagerotate token(String token) {
		this.token = token;
		return this;
	}

	public @Nullable String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Imagerotate(");
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				sb.append("converttitles").append("=").append(__value_converttitles.toString());
				sb.append(", ");
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				sb.append("generator").append("=").append(__value_generator.getValue().toString());
				sb.append(", ");
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				sb.append("pageids")
						.append("=")
						.append(
								__value_pageids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				sb.append("redirects").append("=").append(__value_redirects.toString());
				sb.append(", ");
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				sb.append("revids")
						.append("=")
						.append(
								__value_revids.stream()
										.map(v -> v.toString())
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_rotation = rotation;
			if (__value_rotation != null) {
				sb.append("rotation").append("=").append(__value_rotation.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				sb.append("tags")
						.append("=")
						.append(__value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				sb.append("titles")
						.append("=")
						.append(
								__value_titles.stream()
										.map(v -> v)
										.collect(Collectors.joining("|")));
				sb.append(", ");
			}
		}
		{
			var __value_token = token;
			if (__value_token != null) {
				sb.append("token").append("=").append(__value_token);
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_converttitles = converttitles;
			if (__value_converttitles != null) {
				ctx.addParameter("converttitles", __value_converttitles.toString());
			}
		}
		{
			var __value_generator = generator;
			if (__value_generator != null) {
				ctx.addParameter("generator", __value_generator.getKey().getJsonValue());
				var subCtx = ctx.appendParamPrefix("g");
				__value_generator.getValue().buildRequest(subCtx);
			}
		}
		{
			var __value_pageids = pageids;
			if (__value_pageids != null) {
				ctx.addParameter(
						"pageids",
						__value_pageids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_redirects = redirects;
			if (__value_redirects != null) {
				ctx.addParameter("redirects", __value_redirects.toString());
			}
		}
		{
			var __value_revids = revids;
			if (__value_revids != null) {
				ctx.addParameter(
						"revids",
						__value_revids.stream()
								.map(v -> v.toString())
								.collect(Collectors.joining("|")));
			}
		}
		{
			var __value_rotation = rotation;
			if (__value_rotation != null) {
				ctx.addParameter("rotation", __value_rotation.getJsonValue());
			}
		}
		{
			var __value_tags = tags;
			if (__value_tags != null) {
				ctx.addParameter(
						"tags", __value_tags.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		{
			var __value_titles = titles;
			if (__value_titles != null) {
				ctx.addParameter(
						"titles",
						__value_titles.stream().map(v -> v).collect(Collectors.joining("|")));
			}
		}
		token = ctx.requestToken(QueryTokensType.CSRF);
		{
			var __value_token = token;
			if (__value_token != null) {
				ctx.addParameter("token", __value_token);
			}
		}
	}

	private final Builder builder = new Builder();

	@Override
	public Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Imagerotate.this);
			if (generator != null) {
				generator.getValue().builder().forEachModule(c);
			}
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Imagerotate.this);
			if (generator != null) {
				value = reduce.apply(value, generator.getValue().builder().mapReduce(map, reduce));
			}
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
