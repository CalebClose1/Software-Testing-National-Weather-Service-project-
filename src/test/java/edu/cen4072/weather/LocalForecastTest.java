package edu.cen4072.weather;

import java.net.URI;
import java.util.Set;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;
import static org.testng.Assert.assertTrue;

public class LocalForecastTest extends WeatherBrowser {
    // Types a ZIP code and checks the value in the forecast input.
    @Test(priority = 2)
    public void forecastInputAcceptsZipCode() {
        WebElement input = visible(By.id("inputstring"));
        input.clear();
        input.sendKeys("32306");
        assertEquals(input.getDomProperty("value"), "32306");
        input.clear();
    }

    // Types a city and state and checks the value in the forecast input.
    @Test(priority = 2)
    public void forecastInputAcceptsCityAndState() {
        WebElement input = visible(By.id("inputstring"));
        input.clear();
        input.sendKeys("Tallahassee, FL");
        assertEquals(input.getDomProperty("value"), "Tallahassee, FL");
        input.clear();
    }

    // Checks that the Go button is enabled and has the submit type.
    @Test(priority = 2)
    public void forecastSubmitIsEnabled() {
        WebElement button = visible(By.id("btnSearch"));
        assertTrue(button.isEnabled());
        assertEquals(button.getDomAttribute("type"), "submit");
    }

    // Clicks Location Help and verifies that it opens in a separate browser window.
    @Test(priority = 1)
    public void locationHelpOpensInSeparateWindow() {
        String home = browser.getWindowHandle();
        Set<String> original = browser.getWindowHandles();
        link("#txtHelp", "Location Help").click();
        String help = wait.until(driver -> driver.getWindowHandles().stream()
                .filter(handle -> !original.contains(handle)).findFirst().orElse(null));
        browser.switchTo().window(help);
        try {
            wait.until(ExpectedConditions.urlContains("/ForecastSearchHelp.html"));
            assertEquals(URI.create(browser.getCurrentUrl()).getHost(), "www.weather.gov");
            pauseForDemo();
        } finally {
            browser.close();
            browser.switchTo().window(home);
        }
    }

    // Selects the Tallahassee ZIP suggestion and checks for a visible forecast section.
    @Test(priority = 1)
    public void zipSuggestionOpensTallahasseeForecast() {
        WebElement input = visible(By.id("inputstring"));
        input.clear();
        input.sendKeys("32306");
        By tallahassee = By.xpath("//div[contains(@class,'autocomplete-suggestion')"
                + " and contains(.,'Tallahassee')]");
        highlightForDemo(wait.until(ExpectedConditions.elementToBeClickable(tallahassee)));
        wait.until(ExpectedConditions.elementToBeClickable(tallahassee)).click();
        wait.until(ExpectedConditions.urlContains("/MapClick.php"));
        assertEquals(URI.create(browser.getCurrentUrl()).getHost(), "forecast.weather.gov");
        assertTrue(visible(By.id("seven-day-forecast")).getText().contains("Forecast"));
    }
}
