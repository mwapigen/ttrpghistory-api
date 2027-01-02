/**
 * Named Java module for the generated MediaWiki API client.
 *
 * <p>Exports every generated package and opens them to Jackson for reflective serialization. Shared
 * Jackson and HTTP client modules are required transitively where their types appear in public API
 * signatures.
 */
module online.hegner.mwapigen.ttrpghistory {
	requires transitive com.fasterxml.jackson.annotation;
	requires transitive tools.jackson.core;
	requires transitive tools.jackson.databind;
	requires transitive org.apache.httpcomponents.client5.httpclient5;
	requires transitive org.apache.httpcomponents.core5.httpcore5;
	requires org.apache.commons.lang3;
	requires org.slf4j;
	requires transitive org.jspecify;

	exports online.hegner.mwapigen.ttrpghistory;
	exports online.hegner.mwapigen.ttrpghistory.action;
	exports online.hegner.mwapigen.ttrpghistory.action.common;
	exports online.hegner.mwapigen.ttrpghistory.action.modules;
	exports online.hegner.mwapigen.ttrpghistory.action.parameters;
	exports online.hegner.mwapigen.ttrpghistory.action.responses;
	exports online.hegner.mwapigen.ttrpghistory.common;
	exports online.hegner.mwapigen.ttrpghistory.common.pageref;
	exports online.hegner.mwapigen.ttrpghistory.rest;
	exports online.hegner.mwapigen.ttrpghistory.rest.endpoints.core;
	exports online.hegner.mwapigen.ttrpghistory.rest.endpoints.specs.v0;
	exports online.hegner.mwapigen.ttrpghistory.rest.models.common;
	exports online.hegner.mwapigen.ttrpghistory.rest.models.core;

	opens online.hegner.mwapigen.ttrpghistory to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.action to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.action.common to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.action.modules to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.action.parameters to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.action.responses to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.common to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.common.pageref to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.rest to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.rest.endpoints.core to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.rest.endpoints.specs.v0 to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.rest.models.common to
			tools.jackson.databind;
	opens online.hegner.mwapigen.ttrpghistory.rest.models.core to
			tools.jackson.databind;
}
