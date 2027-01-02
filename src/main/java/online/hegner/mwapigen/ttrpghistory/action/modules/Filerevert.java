package online.hegner.mwapigen.ttrpghistory.action.modules;

import java.util.function.BinaryOperator;
import java.util.function.Consumer;
import java.util.function.Function;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Module.RequestContext;
import online.hegner.mwapigen.ttrpghistory.action.common.TokenModule;
import online.hegner.mwapigen.ttrpghistory.action.parameters.QueryTokensType;
import online.hegner.mwapigen.ttrpghistory.common.ApiResponse;
import org.jspecify.annotations.Nullable;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainAction.MainActionModule;

/**
 * Revert a file to an old version.
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filerevert">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Filerevert</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFileRevert.php">includes/Api/ApiFileRevert.php</a>
 */
public final class Filerevert
		implements Module<ApiResponse>, TokenModule, MainActionModule<ApiResponse> {
	/**
	 * @param archivename Archive name of the revision to revert to.
	 * @param filename Target filename, without the File: prefix.
	 */
	public static Filerevert create(String archivename, String filename) {
		if (archivename == null) {
			throw new NullPointerException("archivename is marked non-null but is null");
		}
		if (filename == null) {
			throw new NullPointerException("filename is marked non-null but is null");
		}
		return new Filerevert(archivename, filename);
	}

	private Filerevert(String archivename, String filename) {
		if (archivename == null) {
			throw new NullPointerException("archivename is marked non-null but is null");
		}
		if (filename == null) {
			throw new NullPointerException("filename is marked non-null but is null");
		}
		this.archivename = archivename;
		this.filename = filename;
	}

	private String archivename;
	@Nullable private String comment;
	private String filename;
	@Nullable private String token;

	/** Archive name of the revision to revert to. */
	public String getArchivename() {
		return this.archivename;
	}

	/** Upload comment. */
	public Filerevert comment(String comment) {
		this.comment = comment;
		return this;
	}

	/** Upload comment. */
	@Nullable
	public String getComment() {
		return this.comment;
	}

	/** Target filename, without the File: prefix. */
	public String getFilename() {
		return this.filename;
	}

	public Filerevert token(String token) {
		this.token = token;
		return this;
	}

	@Nullable
	public String getToken() {
		return this.token;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Filerevert(");
		{
			var __value_archivename = archivename;
			if (__value_archivename != null) {
				sb.append("archivename").append("=").append(__value_archivename);
				sb.append(", ");
			}
		}
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				sb.append("comment").append("=").append(__value_comment);
				sb.append(", ");
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				sb.append("filename").append("=").append(__value_filename);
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
			var __value_archivename = archivename;
			if (__value_archivename != null) {
				ctx.addParameter("archivename", __value_archivename);
			}
		}
		{
			var __value_comment = comment;
			if (__value_comment != null) {
				ctx.addParameter("comment", __value_comment);
			}
		}
		{
			var __value_filename = filename;
			if (__value_filename != null) {
				ctx.addParameter("filename", __value_filename);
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
	public Module.Builder builder() {
		return builder;
	}

	private class Builder extends Module.Builder {
		@Override
		public void forEachModule(Consumer<Module<?>> c) {
			c.accept(Filerevert.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Filerevert.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return true;
		}
	}
}
