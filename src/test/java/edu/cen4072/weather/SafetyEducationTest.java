package edu.cen4072.weather;

import org.openqa.selenium.By;
import org.testng.annotations.Test;
import static org.testng.Assert.assertEquals;

public class SafetyEducationTest extends WeatherBrowser {
    @Test
    public void safetyMenuTargetsSafetyPage() {
        assertDestination("#topnav", "SAFETY", "www.weather.gov", "/safety");
    }

    @Test
    public void educationMenuTargetsEducationPage() {
        assertDestination("#topnav", "EDUCATION", "www.weather.gov", "/education");
    }

    @Test
    public void pastWeatherMenuTargetsClimatePage() {
        assertDestination("#topnav", "PAST WEATHER", "www.weather.gov", "/wrh/climate");
    }

    @Test
    public void safetyMenuOpensWeatherSafetyContent() {
        clickAndCheckPage("#topnav", "SAFETY", "/safety", "Safety");
        assertEquals(visible(By.cssSelector("h1.location-pagetitle")).getText(),
                "Weather Safety for All Hazards");
    }

    @Test
    public void educationMenuOpensNwsEducation() {
        clickAndCheckPage("#topnav", "EDUCATION", "/education", "NWS Education");
    }
}
