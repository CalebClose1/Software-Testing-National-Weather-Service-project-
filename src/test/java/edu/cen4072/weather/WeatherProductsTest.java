package edu.cen4072.weather;

import org.testng.annotations.Test;

public class WeatherProductsTest extends WeatherBrowser {
    // Checks the configured NWS forecast maps destination.
    @Test(priority = 3)
    public void forecastMapsLinkTargetsNwsMaps() {
        assertDestination("#subMenuNav", "FORECAST MAPS", "www.weather.gov", "/forecastmaps");
    }

    // Checks the configured standard continental radar destination.
    @Test(priority = 3)
    public void radarLinkTargetsStandardConusRadar() {
        assertDestination("#subMenuNav", "RADAR", "radar.weather.gov", "/region/conus/standard");
    }

    // Checks the configured National Water Prediction Service destination.
    @Test(priority = 3)
    public void waterLinkTargetsNationalWaterPredictionService() {
        assertDestination("#subMenuNav", "RIVERS, LAKES, RAINFALL", "water.noaa.gov", "");
    }

    // Checks the configured NWS air quality destination.
    @Test(priority = 3)
    public void airQualityLinkTargetsNwsAirQuality() {
        assertDestination("#subMenuNav", "AIR QUALITY", "airquality.weather.gov", "");
    }

    // Checks the configured NWS satellite destination.
    @Test(priority = 3)
    public void satelliteLinkTargetsNwsSatellitePage() {
        assertDestination("#subMenuNav", "SATELLITE", "www.weather.gov", "/satellite");
    }
}
