package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class SafetyEducationTest extends WeatherBrowser {
    // Checks the Safety menu link’s configured destination.
    @Test(priority = 3)
    public void safetyMenuTargetsSafetyPage() {
        assertDestination("#topnav", "SAFETY", "www.weather.gov", "/safety");
    }

    // Checks the Education menu link’s configured destination.
    @Test(priority = 3)
    public void educationMenuTargetsEducationPage() {
        assertDestination("#topnav", "EDUCATION", "www.weather.gov", "/education");
    }

    // Checks the Past Weather menu link’s configured climate destination.
    @Test(priority = 3)
    public void pastWeatherMenuTargetsClimatePage() {
        assertDestination("#topnav", "PAST WEATHER", "www.weather.gov", "/wrh/climate");
    }

    // Clicks Safety and waits for the destination page and its safety heading.
    @Test(priority = 1)
    public void safetyMenuOpensWeatherSafetyContent() {
        clickAndCheckPage("#topnav", "SAFETY", "/safety", "Safety");
        assertEquals(visible(By.cssSelector("h1.location-pagetitle")).getText(),
                "Weather Safety for All Hazards");
    }

    // Clicks Education and waits for the expected page and title.
    @Test(priority = 1)
    public void educationMenuOpensNwsEducation() {
        clickAndCheckPage("#topnav", "EDUCATION", "/education", "NWS Education");
    }
}
