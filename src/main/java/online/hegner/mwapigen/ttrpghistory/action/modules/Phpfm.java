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
import online.hegner.mwapigen.ttrpghistory.action.parameters.PhpfmFormatversion;
import online.hegner.mwapigen.ttrpghistory.action.parameters.MainFormat.MainFormatModule;

/**
 * Output data in serialized PHP format (pretty-print in HTML).
 *
 * <p>API documentation: <a
 * href="https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats">https://www.mediawiki.org/wiki/Special:MyLanguage/API:Data_formats</a>
 *
 * <p>MediaWiki source: <a
 * href="https://github.com/wikimedia/mediawiki/blob/master/includes/Api/ApiFormatPhp.php">includes/Api/ApiFormatPhp.php</a>
 */
public class Phpfm implements Module<ApiResponse>, MainFormatModule<ApiResponse> {
	public static Phpfm create() {
		return new Phpfm();
	}

	private Phpfm() {}

	private @Nullable PhpfmFormatversion formatversion;
	private @Nullable Boolean wrappedhtml;

	public Phpfm formatversion(PhpfmFormatversion formatversion) {
		this.formatversion = formatversion;
		return this;
	}

	public @Nullable PhpfmFormatversion getFormatversion() {
		return this.formatversion;
	}

	public Phpfm wrappedhtml(Boolean wrappedhtml) {
		this.wrappedhtml = wrappedhtml;
		return this;
	}

	public @Nullable Boolean getWrappedhtml() {
		return this.wrappedhtml;
	}

	@Override
	public java.util.EnumSet<Site> supportedSites() {
		return Site.SET_ALL;
	}

	public String toString() {
		var sb = new StringBuilder().append("Phpfm(");
		{
			var __value_formatversion = formatversion;
			if (__value_formatversion != null) {
				sb.append("formatversion").append("=").append(__value_formatversion.getJsonValue());
				sb.append(", ");
			}
		}
		{
			var __value_wrappedhtml = wrappedhtml;
			if (__value_wrappedhtml != null) {
				sb.append("wrappedhtml").append("=").append(__value_wrappedhtml.toString());
				sb.append(", ");
			}
		}
		return sb.append(")").toString();
	}

	@Override
	public void buildRequest(RequestContext ctx) {
		{
			var __value_formatversion = formatversion;
			if (__value_formatversion != null) {
				ctx.addParameter("formatversion", __value_formatversion.getJsonValue());
			}
		}
		{
			var __value_wrappedhtml = wrappedhtml;
			if (__value_wrappedhtml != null) {
				ctx.addParameter("wrappedhtml", __value_wrappedhtml.toString());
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
			c.accept(Phpfm.this);
		}

		@Override
		public <T> T mapReduce(Function<Module<?>, T> map, BinaryOperator<T> reduce) {
			T value = map.apply(Phpfm.this);
			return value;
		}

		@Override
		protected boolean internalRequiresPost() {
			return false;
		}
	}
}
