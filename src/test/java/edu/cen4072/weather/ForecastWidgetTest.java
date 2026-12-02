package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class ForecastWidgetTest extends WeatherBrowser {
    @Test
    public void widgetShowsCustomizationTitle() {
        assertTrue(visible(By.id("myfcst-title")).getText().contains("Weather.gov"));
    }

    @Test
    public void widgetLabelsLocationField() {
        assertTrue(visible(By.cssSelector("label[for='myfcst-location-input']")).getText().contains("ZIP Code"));
    }

    @Test
    public void widgetAcceptsPostalCode() {
        WebElement input = visible(By.id("myfcst-location-input"));
        input.clear();
        input.sendKeys("32306");
        assertEquals(input.getDomProperty("value"), "32306");
        input.clear();
    }

    @Test
    public void rememberPreferenceCanBeToggled() {
        WebElement remember = visible(By.id("myfcst-remember"));
        boolean initial = remember.isSelected();
        remember.click();
        try {
            assertEquals(remember.isSelected(), !initial);
        } finally {
            remember.click();
        }
        assertEquals(remember.isSelected(), initial);
    }

    @Test
    public void getWeatherButtonIsEnabled() {
        WebElement button = visible(By.id("myfcst-submit"));
        assertTrue(button.isEnabled());
        assertEquals(button.getDomProperty("value"), "Get Weather");
    }
}
