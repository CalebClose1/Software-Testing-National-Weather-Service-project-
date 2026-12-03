package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HomePageTest extends WeatherBrowser {
    // Checks that the page title identifies the National Weather Service.
    @Test(priority = 2)
    public void homepageHasNationalWeatherServiceTitle() {
        if (isVisibleDemo()) {
            visible(By.id("topnav"));
        }
        assertEquals(browser.getTitle(), "National Weather Service");
    }

    // Checks that the Home option is visible in the main menu.
    @Test(priority = 2)
    public void primaryNavigationShowsHome() {
        assertTrue(link("#topnav", "HOME").isDisplayed());
    }

    // Checks that the Forecast option is visible in the main menu.
    @Test(priority = 2)
    public void primaryNavigationShowsForecast() {
        assertTrue(link("#topnav", "FORECAST").isDisplayed());
    }

    // Checks that the Search option is visible in the main menu.
    @Test(priority = 2)
    public void primaryNavigationShowsSearch() {
        assertTrue(link("#topnav", "SEARCH").isDisplayed());
    }

    // Checks that the forecast field label mentions both city and ZIP input.
    @Test(priority = 2)
    public void localForecastLabelExplainsSupportedInputs() {
        WebElement label = visible(By.cssSelector("label[for='inputstring']"));
        assertTrue(label.getText().contains("City, St"));
        assertTrue(label.getText().contains("ZIP code"));
    }
}
