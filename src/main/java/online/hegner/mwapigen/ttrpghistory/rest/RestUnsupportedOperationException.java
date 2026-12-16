package online.hegner.mwapigen.ttrpghistory.rest;

import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.common.Exceptions.ApiRuntimeException;
import lombok.Getter;

@Getter
public class RestUnsupportedOperationException extends ApiRuntimeException {
	private final String operation;
	private final Site site;

	public RestUnsupportedOperationException(String operation, Site site) {
		super("REST operation "+operation+" is not supported by site "+site);
		this.operation = operation;
		this.site = site;
	}
}
