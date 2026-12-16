package online.hegner.mwapigen.ttrpghistory.common;

import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;
import lombok.RequiredArgsConstructor;
import lombok.Getter;
import online.hegner.mwapigen.ttrpghistory.Site;

@Getter
@RequiredArgsConstructor
public enum UserGroup {
	STAR("*"),
	BOT("bot"),
	PATRON("patron"),
	SYSOP("sysop"),
	TECHADMIN("techadmin"),
	USER("user"),
	;
	private final String name;

	@JsonValue
	public String getJsonValue() {
		return name;
	}

	@JsonCreator
	public static UserGroup fromJson(String name) {
		for (var value : values()) {
			if (value.getName().equals(name)) return value;
		}
		throw new IllegalArgumentException("Unknown user group " + name);
	}
}
