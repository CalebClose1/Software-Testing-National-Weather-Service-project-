# Weather.gov browser regression suite

CEN 4072 Software Testing project for the National Weather Service's public website.
Eight TestNG classes contain 41 browser-level checks. The tests exercise public
UI behavior, including the forecast lookup and a published forecast-zone download.

## Run the suite

Install JDK 17 or newer, Maven 3.9 or newer, and Google Chrome. The first run may need
internet access to download Maven dependencies and ChromeDriver. Selenium Manager
locates Chrome and resolves a matching driver. The suite runs serially.

```sh
mvn test
mvn -Dheadless=false test
```

The first command runs headlessly. Use the second for the class demonstration.
Visible runs pause for two seconds at highlights and selected demo steps.
Demo runs scroll the element under test into view and outline it in orange.
For checks of hidden search fields, the Search menu is highlighted.
Headless runs skip these pauses by default. For three-second pauses, run
`mvn -Dheadless=false -Ddemo.pause.ms=3000 test`. Set `demo.pause.ms=0` to
turn off the demo pauses.
The combined suite is declared in `testng.xml`. Open
`target/surefire-reports/index.html` after the run for the TestNG report.
If a browser check fails, look in `target/screenshots/` for its screenshot.

## Class demonstration

1. Start screen recording and show the eight classes and `testng.xml`.
2. Open `LocalForecastTest` and explain the ZIP suggestion, forecast assertion,
   and Location Help window handling.
3. From IntelliJ's Terminal at the project root, run `mvn -Dheadless=false test`.
   Plain `mvn test` runs headlessly, so the audience will only see the terminal output.
4. Show the Maven totals and the TestNG report. Expand the results and show all
   eight classes. Keep the recording for the in-class fallback.
5. In the report and slides, enter the actual team contributions and course details.
   Add the public repository URL to the report and submit the code ZIP with it.

### What to show in Chrome

- **Local forecast:** Enter ZIP code `32306`, select the Tallahassee suggestion,
  and show the forecast section. Demonstrate how Location Help opens another
  window and how the test switches back.
- **Forecast widget:** Show ZIP entry and the Remember Me toggle. The tests
  check the entered value and checkbox state.
- **Alerts map:** Show the continental map. The test waits for the image
  to load and checks for defined clickable areas.
- **Forecast-zone download:** Chrome clicks the ZIP link on the NWS Public
  Forecast Zones page. The test checks the downloaded ZIP against the published
  checksum and confirms it contains a nonempty shapefile.
- **Link destinations:** All five footer checks and all five weather product
  checks read link URLs. So do three Safety and Education checks, one Site
  Search check, and the Active Alerts link check. They verify the configured
  host and path without opening those pages. The two Safety and Education
  navigation tests click their links and wait for the destination pages.

### How to explain the code

- TestNG runs lower priority numbers first within the suite's test group.
  Priority 1 covers main workflows, priority 2 covers interface and map checks,
  and priority 3 covers configured links and search settings. Tests do not
  depend on earlier tests passing.
- `wait.until(driver -> ...)` gives Selenium a condition to check repeatedly.
  In the page navigation helper, the condition succeeds when the URL path matches.
- On each poll, the window-handle stream looks for a handle that wasn't in the
  original set. Selenium switches to that handle to inspect the help window.
- `URI.create(...)` splits an address into parts. The link check compares
  the host and path directly.
- `WeatherBrowser` is the shared base class. It opens and closes Chrome,
  provides wait and navigation helpers, and captures screenshots on failure.

## Scope and live dependencies

The suite checks public UI controls, destination links, map images and selected
navigation flows. It avoids fixed weather values, alert counts and report timings.
Explicit waits cover dynamic elements and window creation. If a site challenge,
network error or outage appears, save the failure evidence and diagnose it before
rerunning. The checks use the live site, including the forecast geocoder, and can
fail when those dependencies are unavailable.
