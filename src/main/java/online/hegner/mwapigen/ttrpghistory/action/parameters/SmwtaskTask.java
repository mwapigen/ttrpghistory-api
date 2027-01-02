package online.hegner.mwapigen.ttrpghistory.action.parameters;

import online.hegner.mwapigen.ttrpghistory.Site;

/** Defines the task type */
public enum SmwtaskTask {
	CHECK_QUERY("check-query", Site.SET_ALL),
	DUPLICATE_LOOKUP("duplicate-lookup", Site.SET_ALL),
	INSERT_JOB("insert-job", Site.SET_ALL),
	RUN_ENTITY_EXAMINER("run-entity-examiner", Site.SET_ALL),
	RUN_JOBLIST("run-joblist", Site.SET_ALL),
	TABLE_STATISTICS("table-statistics", Site.SET_ALL),
	UPDATE("update", Site.SET_ALL);
	private final String jsonValue;
	private final java.util.EnumSet<Site> supportedSites;

	public String getJsonValue() {
		return this.jsonValue;
	}

	public java.util.EnumSet<Site> getSupportedSites() {
		return this.supportedSites;
	}

	private SmwtaskTask(String jsonValue, java.util.EnumSet<Site> supportedSites) {
		this.jsonValue = jsonValue;
		this.supportedSites = supportedSites;
	}
}
