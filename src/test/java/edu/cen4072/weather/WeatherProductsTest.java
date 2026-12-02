package edu.cen4072.weather;

import org.testng.annotations.Test;

public class WeatherProductsTest extends WeatherBrowser {
    @Test
    public void forecastMapsLinkTargetsNwsMaps() {
        assertDestination("#subMenuNav", "FORECAST MAPS", "www.weather.gov", "/forecastmaps");
    }

    @Test
    public void radarLinkTargetsStandardConusRadar() {
        assertDestination("#subMenuNav", "RADAR", "radar.weather.gov", "/region/conus/standard");
    }

    @Test
    public void waterLinkTargetsNationalWaterPredictionService() {
        assertDestination("#subMenuNav", "RIVERS, LAKES, RAINFALL", "water.noaa.gov", "");
    }

    @Test
    public void airQualityLinkTargetsNwsAirQuality() {
        assertDestination("#subMenuNav", "AIR QUALITY", "airquality.weather.gov", "");
    }

    @Test
    public void satelliteLinkTargetsNwsSatellitePage() {
        assertDestination("#subMenuNav", "SATELLITE", "www.weather.gov", "/satellite");
    }
}
