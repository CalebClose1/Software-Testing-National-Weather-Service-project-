package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class HomePageTest extends WeatherBrowser {
    @Test
    public void homepageHasNationalWeatherServiceTitle() {
        assertEquals(browser.getTitle(), "National Weather Service");
    }

    @Test
    public void primaryNavigationShowsHome() {
        assertTrue(link("#topnav", "HOME").isDisplayed());
    }

    @Test
    public void primaryNavigationShowsForecast() {
        assertTrue(link("#topnav", "FORECAST").isDisplayed());
    }

    @Test
    public void primaryNavigationShowsSearch() {
        assertTrue(link("#topnav", "SEARCH").isDisplayed());
    }

    @Test
    public void localForecastLabelExplainsSupportedInputs() {
        WebElement label = visible(By.cssSelector("label[for='inputstring']"));
        assertTrue(label.getText().contains("City, St"));
        assertTrue(label.getText().contains("ZIP code"));
    }
}
