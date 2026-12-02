package edu.cen4072.weather;

import org.testng.annotations.Test;

public class FooterResourcesTest extends WeatherBrowser {
    // Checks the configured NWS disclaimer destination.
    @Test(priority = 3)
    public void footerLinksToDisclaimer() {
        assertDestination("#footer_required_links", "Disclaimer", "www.weather.gov", "/disclaimer");
    }

    // Checks the configured NWS help destination.
    @Test(priority = 3)
    public void footerLinksToHelp() {
        assertDestination("#footer_required_links", "Help", "www.weather.gov", "/help");
    }

    // Checks the configured NWS glossary destination.
    @Test(priority = 3)
    public void footerLinksToGlossary() {
        assertDestination("#footer_required_links", "Glossary", "www.weather.gov", "/glossary");
    }

    // Checks the configured NWS privacy policy destination.
    @Test(priority = 3)
    public void footerLinksToPrivacyPolicy() {
        assertDestination("#footer_required_links", "Privacy Policy", "www.weather.gov", "/privacy");
    }

    // Checks the configured NOAA Freedom of Information Act destination.
    @Test(priority = 3)
    public void footerLinksToNoaaFreedomOfInformation() {
        assertDestination("#footer_required_links", "Freedom of Information Act (FOIA)", "www.noaa.gov", "/foia-freedom-of-information-act");
    }
}
