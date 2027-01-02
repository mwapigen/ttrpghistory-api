package online.hegner.mwapigen.ttrpghistory.action.responses;

import java.util.Objects;
import org.apache.commons.lang3.StringUtils;
import org.jspecify.annotations.Nullable;

/** A Semantic MediaWiki geographic coordinate value ({@code LATITUDE,LONGITUDE[,ALTITUDE]}). */
public final class SMWGeoCoord {
	private final double latitude;
	private final double longitude;
	@Nullable private final Double altitude;

	/**
	 * Parses a serialized coordinate value.
	 *
	 * @param raw the serialized coordinate
	 * @return the parsed coordinate
	 */
	public static SMWGeoCoord parse(String raw) {
		var parts = StringUtils.splitPreserveAllTokens(Objects.requireNonNull(raw, "raw"), ",", 3);
		if (parts.length < 2 || parts.length > 3)
			throw new IllegalArgumentException("Invalid Semantic MediaWiki coordinates: " + raw);
		try {
			double latitude = Double.parseDouble(parts[0].strip());
			double longitude = Double.parseDouble(parts[1].strip());
			Double altitude = parts.length == 3 ? Double.valueOf(parts[2].strip()) : null;
			return new SMWGeoCoord(latitude, longitude, altitude);
		} catch (NumberFormatException e) {
			throw new IllegalArgumentException("Invalid Semantic MediaWiki coordinates: " + raw, e);
		}
	}

	public double getLatitude() {
		return this.latitude;
	}

	public double getLongitude() {
		return this.longitude;
	}

	@Nullable
	public Double getAltitude() {
		return this.altitude;
	}

	@Override
	public boolean equals(Object o) {
		if (o == this) return true;
		if (!(o instanceof SMWGeoCoord)) return false;
		SMWGeoCoord other = (SMWGeoCoord) o;
		if (Double.compare(this.getLatitude(), other.getLatitude()) != 0) return false;
		if (Double.compare(this.getLongitude(), other.getLongitude()) != 0) return false;
		Object this$altitude = this.getAltitude();
		Object other$altitude = other.getAltitude();
		if (this$altitude == null ? other$altitude != null : !this$altitude.equals(other$altitude))
			return false;
		return true;
	}

	@Override
	public int hashCode() {
		int PRIME = 59;
		int result = 1;
		long $latitude = Double.doubleToLongBits(this.getLatitude());
		result = result * PRIME + (int) ($latitude >>> 32 ^ $latitude);
		long $longitude = Double.doubleToLongBits(this.getLongitude());
		result = result * PRIME + (int) ($longitude >>> 32 ^ $longitude);
		Object $altitude = this.getAltitude();
		result = result * PRIME + ($altitude == null ? 43 : $altitude.hashCode());
		return result;
	}

	@Override
	public String toString() {
		return "SMWGeoCoord(latitude="
				+ this.getLatitude()
				+ ", longitude="
				+ this.getLongitude()
				+ ", altitude="
				+ this.getAltitude()
				+ ")";
	}

	public SMWGeoCoord(double latitude, double longitude, @Nullable Double altitude) {
		this.latitude = latitude;
		this.longitude = longitude;
		this.altitude = altitude;
	}
}
