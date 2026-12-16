package online.hegner.mwapigen.ttrpghistory.action.parameters;

import com.fasterxml.jackson.annotation.JsonValue;
import online.hegner.mwapigen.ttrpghistory.Site;
import online.hegner.mwapigen.ttrpghistory.action.common.Module;
import online.hegner.mwapigen.ttrpghistory.action.common.Submodule;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/** Defines the task type */
@Getter
@RequiredArgsConstructor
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
}
