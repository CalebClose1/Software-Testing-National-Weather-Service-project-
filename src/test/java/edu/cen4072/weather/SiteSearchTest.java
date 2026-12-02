package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class SiteSearchTest extends WeatherBrowser {
    @Test
    public void searchMenuTargetsNwsSearchPage() {
        assertDestination("#topnav", "SEARCH", "www.weather.gov", "/search");
    }

    @Test
    public void searchFormUsesPublicSearchProvider() {
        WebElement form = browser.findElement(By.cssSelector("#site-search form"));
        assertEquals(form.getDomProperty("action"), "https://search.usa.gov/search");
        assertEquals(form.getDomProperty("method"), "get");
    }

    @Test
    public void searchQueryHasAssociatedLabel() {
        WebElement label = browser.findElement(By.cssSelector("#site-search label[for='query']"));
        assertEquals(label.getDomProperty("textContent").strip(), "Search For");
    }

    @Test
    public void searchDefaultsToNwsScope() {
        assertTrue(browser.findElement(By.id("nws")).isSelected());
        assertFalse(browser.findElement(By.id("noaa")).isSelected());
    }

    @Test
    public void allNoaaScopeUsesNoaaAffiliate() {
        WebElement scope = browser.findElement(By.id("noaa"));
        assertEquals(scope.getDomAttribute("name"), "affiliate");
        assertEquals(scope.getDomAttribute("value"), "noaa.gov");
    }
}
