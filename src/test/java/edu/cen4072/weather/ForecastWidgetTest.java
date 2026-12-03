package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ForecastWidgetTest extends WeatherBrowser {
    // Checks that the widget heading identifies Weather.gov.
    @Test(priority = 2)
    public void widgetShowsCustomizationTitle() {
        assertTrue(visible(By.id("myfcst-title")).getText().contains("Weather.gov"));
    }

    // Checks that the location field has a visible label that mentions ZIP codes.
    @Test(priority = 2)
    public void widgetLabelsLocationField() {
        assertTrue(visible(By.cssSelector("label[for='myfcst-location-input']")).getText().contains("ZIP Code"));
    }

    // Types a ZIP code and verifies the widget keeps the entered value.
    @Test(priority = 2)
    public void widgetAcceptsPostalCode() {
        WebElement input = visible(By.id("myfcst-location-input"));
        input.clear();
        input.sendKeys("32306");
        assertEquals(input.getDomProperty("value"), "32306");
        input.clear();
    }

    // Clicks Remember Me, verifies the selection changes, and restores its original state.
    @Test(priority = 1)
    public void rememberPreferenceCanBeToggled() {
        WebElement remember = visible(By.id("myfcst-remember"));
        boolean initial = remember.isSelected();
        remember.click();
        try {
            assertEquals(remember.isSelected(), !initial);
            highlightForDemo(remember);
        } finally {
            remember.click();
        }
        assertEquals(remember.isSelected(), initial);
    }

    // Checks that the Get Weather button is enabled and correctly labeled.
    @Test(priority = 2)
    public void getWeatherButtonIsEnabled() {
        WebElement button = visible(By.id("myfcst-submit"));
        assertTrue(button.isEnabled());
        assertEquals(button.getDomProperty("value"), "Get Weather");
    }
}
