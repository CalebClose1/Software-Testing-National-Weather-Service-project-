package edu.cen4072.weather;

import org.testng.annotations.Test;

public class FooterResourcesTest extends WeatherBrowser {
    @Test
    public void footerLinksToDisclaimer() {
        assertDestination("#footer_required_links", "Disclaimer", "www.weather.gov", "/disclaimer");
    }

    @Test
    public void footerLinksToHelp() {
        assertDestination("#footer_required_links", "Help", "www.weather.gov", "/help");
    }

    @Test
    public void footerLinksToGlossary() {
        assertDestination("#footer_required_links", "Glossary", "www.weather.gov", "/glossary");
    }

    @Test
    public void footerLinksToPrivacyPolicy() {
        assertDestination("#footer_required_links", "Privacy Policy", "www.weather.gov", "/privacy");
    }

    @Test
    public void footerLinksToNoaaFreedomOfInformation() {
        assertDestination("#footer_required_links", "Freedom of Information Act (FOIA)", "www.noaa.gov", "/foia-freedom-of-information-act");
    }
}
