package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class AlertsMapTest extends WeatherBrowser {
    // Checks the Active Alerts link’s configured destination.
    @Test(priority = 3)
    public void activeAlertsLinkTargetsNwsAlerts() {
        assertDestination("#subMenuNav", "ACTIVE ALERTS", "www.weather.gov", "/alerts");
    }

    // Waits for the continental map image to load and checks its map areas.
    @Test(priority = 1)
    public void continentalMapIsLoaded() {
        assertMapImage("us", "US_large_imagemap_800_500");
    }

    // Waits for the Alaska map image to load and checks its map areas.
    @Test(priority = 2)
    public void alaskaMapIsLoaded() {
        assertMapImage("alaska", "alaska_imagemap_130_115");
    }

    // Waits for the Hawaii map image to load and checks its map areas.
    @Test(priority = 2)
    public void hawaiiMapIsLoaded() {
        assertMapImage("hawaii", "hawaii_imagemap");
    }

    // Checks for at least one named continental map area with an HTTPS destination.
    @Test(priority = 2)
    public void continentalMapIncludesNamedClickableRegions() {
        if (isVisibleDemo()) {
            visible(By.id("us"));
        }
        By regions = By.cssSelector("map#US_large_imagemap_800_500 area[alt][href]");
        assertTrue(browser.findElements(regions).stream().anyMatch(region ->
                !region.getDomAttribute("alt").isBlank()
                        && region.getDomProperty("href").startsWith("https://")),
                "Expected at least one named region with a safe navigation destination");
    }

    private void assertMapImage(String imageId, String mapId) {
        WebElement image = visible(By.id(imageId));
        assertEquals(image.getDomAttribute("usemap"), "#" + mapId);
        wait.until(driver -> Boolean.TRUE.equals(((JavascriptExecutor) driver).executeScript(
                "return arguments[0].complete && arguments[0].naturalWidth > 0;", image)));
        assertTrue(browser.findElement(By.id(mapId)).findElements(By.tagName("area")).size() > 0,
                "Expected clickable areas for " + imageId);
    }
}
