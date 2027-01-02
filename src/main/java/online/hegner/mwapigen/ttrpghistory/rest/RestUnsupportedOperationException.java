package online.hegner.mwapigen.ttrpghistory.rest;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.Exceptions.ApiRuntimeException;

/** Thrown when a REST operation is not supported on the target site. */
public class RestUnsupportedOperationException extends ApiRuntimeException {
	private final String operation;
	private final Site site;

	/** Creates an unsupported-operation exception. */
	public RestUnsupportedOperationException(String operation, Site site) {
		super("REST operation " + operation + " is not supported by site " + site);
		this.operation = operation;
		this.site = site;
	}

	public String getOperation() {
		return this.operation;
	}

	public Site getSite() {
		return this.site;
	}
}
