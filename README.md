# Weather.gov browser regression suite

CEN 4072 Software Testing project for the National Weather Service's public website.
Eight TestNG classes contain five browser-level checks each. The tests exercise public
UI behavior, including integration between the forecast lookup and the forecast page.

## Run the suite

Install JDK 17 or newer, Maven 3.9 or newer, and Google Chrome. The first run may need
internet access to download Maven dependencies and ChromeDriver. Selenium Manager
locates Chrome and resolves a matching driver. The suite runs serially.

```sh
mvn test
mvn -Dheadless=false test
```

The first command runs headlessly. Use the second for the class demonstration.
The combined suite is declared in `testng.xml`. Open
`target/surefire-reports/index.html` after the run for the TestNG report.
If a browser check fails, look in `target/screenshots/` for its screenshot.

## Class demonstration

1. Start screen recording and show the eight classes and `testng.xml`.
2. Open `LocalForecastTest` and explain the ZIP suggestion, forecast assertion,
   and Location Help window handling.
3. Run the suite in visible Chrome from the project root.
4. Show the Maven totals and the TestNG report. Expand the results and show all
   eight classes. Keep the recording for the in-class fallback.
5. In the report and slides, enter the actual team contributions and course details.
   Add the public repository URL to the report and submit the code ZIP with it.

## Scope and live dependencies

The suite checks public UI controls, destination links, map images and selected
navigation flows. It avoids fixed weather values, alert counts and report timings.
Explicit waits cover dynamic elements and window creation. If a site challenge,
network error or outage appears, save the failure evidence and diagnose it before
rerunning. The checks use the live site, including the forecast geocoder, and can
fail when those dependencies are unavailable.
