package online.hegner.mwapigen.ttrpghistory;

import java.util.EnumSet;

public enum Site {
	PF(
			"https://pathfinderwiki.com",
			"https://pathfinderwiki.com/w/api.php",
			"https://pathfinderwiki.com/w/rest.php",
			"PathfinderWiki",
			"PathfinderWiki talk"),
	SF(
			"https://starfinderwiki.com",
			"https://starfinderwiki.com/w/api.php",
			"https://starfinderwiki.com/w/rest.php",
			"StarfinderWiki",
			"StarfinderWiki talk");
	public static final EnumSet<Site> SET_ALL = EnumSet.allOf(Site.class);
	private final String baseURL;
	private final String apiURL;
	private final String restURL;
	private final String projectNamespace;
	private final String projectTalkNamespace;

	public String getProjectNamespacePrefix() {
		return projectNamespace + ":";
	}

	public String getProjectTalkNamespacePrefix() {
		return projectTalkNamespace + ":";
	}

	public String getBaseURL() {
		return this.baseURL;
	}

	public String getApiURL() {
		return this.apiURL;
	}

	public String getRestURL() {
		return this.restURL;
	}

	public String getProjectNamespace() {
		return this.projectNamespace;
	}

	public String getProjectTalkNamespace() {
		return this.projectTalkNamespace;
	}

	private Site(
			String baseURL,
			String apiURL,
			String restURL,
			String projectNamespace,
			String projectTalkNamespace) {
		this.baseURL = baseURL;
		this.apiURL = apiURL;
		this.restURL = restURL;
		this.projectNamespace = projectNamespace;
		this.projectTalkNamespace = projectTalkNamespace;
	}
}
