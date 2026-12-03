package edu.cen4072.weather;

import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.DigestInputStream;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Duration;
import java.util.Comparator;
import java.util.HexFormat;
import java.util.Map;
import java.util.zip.ZipFile;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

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

    // Clicks a published forecast-zone ZIP and verifies the complete downloaded file.
    @Test(priority = 1)
    public void forecastZonesZipDownloadsAndMatchesPublishedChecksum()
            throws IOException, NoSuchAlgorithmException {
        String archiveName = "z_16ap26.zip";
        String publishedChecksum = "004dc6501dc3d50e7b36652cb9d02bd3";
        Path directory = Files.createTempDirectory("weather-forecast-zones-");
        Path archive = directory.resolve(archiveName);
        try {
            // Give this browser session an isolated folder for the download.
            ((ChromeDriver) browser).executeCdpCommand("Browser.setDownloadBehavior",
                    Map.of("behavior", "allow", "downloadPath", directory.toString()));
            browser.get("https://www.weather.gov/gis/publiczones");
            visible(By.linkText(archiveName)).click();
            new WebDriverWait(browser, Duration.ofSeconds(45))
                    .withMessage("Expected Chrome to finish downloading " + archiveName)
                    .until(driver -> Files.isRegularFile(archive));

            MessageDigest checksum = MessageDigest.getInstance("MD5");
            try (var input = new DigestInputStream(Files.newInputStream(archive), checksum)) {
                input.transferTo(OutputStream.nullOutputStream());
            }
            assertEquals(HexFormat.of().formatHex(checksum.digest()), publishedChecksum,
                    "Downloaded ZIP must match the checksum published by NWS");
            try (ZipFile zip = new ZipFile(archive.toFile())) {
                assertTrue(zip.stream().anyMatch(entry ->
                        entry.getName().endsWith(".shp") && entry.getSize() > 0),
                        "Forecast-zone ZIP must contain a nonempty shapefile");
            }
        } finally {
            try (var files = Files.walk(directory)) {
                for (Path file : files.sorted(Comparator.reverseOrder()).toList()) {
                    Files.deleteIfExists(file);
                }
            }
        }
    }
}
