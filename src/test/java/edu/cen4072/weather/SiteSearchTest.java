package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class SiteSearchTest extends WeatherBrowser {
    // Checks the Search menu link’s configured destination.
    @Test(priority = 3)
    public void searchMenuTargetsNwsSearchPage() {
        assertDestination("#topnav", "SEARCH", "www.weather.gov", "/search");
    }

    // Checks which provider and HTTP method the search form is configured to use.
    @Test(priority = 3)
    public void searchFormUsesPublicSearchProvider() {
        WebElement form = browser.findElement(By.cssSelector("#site-search form"));
        showSearchControl(form);
        assertEquals(form.getDomProperty("action"), "https://search.usa.gov/search");
        assertEquals(form.getDomProperty("method"), "get");
    }

    // Checks that the search query field has an associated label.
    @Test(priority = 2)
    public void searchQueryHasAssociatedLabel() {
        WebElement label = browser.findElement(By.cssSelector("#site-search label[for='query']"));
        showSearchControl(label);
        assertEquals(label.getDomProperty("textContent").strip(), "Search For");
    }

    // Checks which search scope is selected when the page opens.
    @Test(priority = 2)
    public void searchDefaultsToNwsScope() {
        WebElement nws = browser.findElement(By.id("nws"));
        showSearchControl(nws);
        assertTrue(nws.isSelected());
        assertFalse(browser.findElement(By.id("noaa")).isSelected());
    }

    // Checks the affiliate parameter the All NOAA option is configured to use.
    @Test(priority = 3)
    public void allNoaaScopeUsesNoaaAffiliate() {
        WebElement scope = browser.findElement(By.id("noaa"));
        showSearchControl(scope);
        assertEquals(scope.getDomAttribute("name"), "affiliate");
        assertEquals(scope.getDomAttribute("value"), "noaa.gov");
    }

    private void showSearchControl(WebElement control) {
        if (isVisibleDemo()) {
            if (control.isDisplayed()) {
                highlightForDemo(control);
            } else {
                link("#topnav", "SEARCH");
            }
        }
    }
}
