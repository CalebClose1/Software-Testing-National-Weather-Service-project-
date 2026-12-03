package edu.cen4072.weather;

import java.io.IOException;
import java.net.URI;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.PageLoadStrategy;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import static org.testng.Assert.assertEquals;

public abstract class WeatherBrowser {
    private static final String HOME = "https://www.weather.gov/";
    protected WebDriver browser;
    protected WebDriverWait wait;
    private long demoPauseMillis;

    @BeforeClass
    public void startBrowser() {
        ChromeOptions options = new ChromeOptions();
        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        boolean headless = Boolean.parseBoolean(System.getProperty("headless", "true"));
        demoPauseMillis = Math.max(0L, Long.getLong("demo.pause.ms", headless ? 0L : 2000L));
        if (headless) {
            options.addArguments("--headless=new");
        }
        String binary = System.getProperty("chrome.binary");
        if (binary != null) {
            options.setBinary(binary);
        }
        browser = new ChromeDriver(options);
        browser.manage().window().setSize(new Dimension(1440, 1000));
        browser.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));
        wait = new WebDriverWait(browser, Duration.ofSeconds(20));
    }

    @BeforeMethod
    public void openHome() {
        if (!HOME.equals(browser.getCurrentUrl())) {
            browser.get(HOME);
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("inputstring")));
    }

    @AfterMethod(alwaysRun = true)
    public void captureFailure(ITestResult result) {
        if (result.isSuccess() || browser == null) {
            return;
        }
        try {
            Path directory = Files.createDirectories(Path.of("target", "screenshots"));
            Path file = directory.resolve(getClass().getSimpleName() + "-" + result.getName() + ".png");
            Files.write(file, ((TakesScreenshot) browser).getScreenshotAs(OutputType.BYTES));
        } catch (IOException | WebDriverException exception) {
            Reporter.log("Could not capture screenshot: " + exception.getMessage(), true);
        }
    }

    @AfterClass(alwaysRun = true)
    public void closeBrowser() {
        if (browser != null) {
            browser.quit();
        }
    }

    protected WebElement visible(By locator) {
        return highlightForDemo(wait.until(ExpectedConditions.visibilityOfElementLocated(locator)));
    }

    // Give the audience time to see the browser without changing Selenium's explicit waits.
    protected void pauseForDemo() {
        if (demoPauseMillis == 0) {
            return;
        }
        try {
            Thread.sleep(demoPauseMillis);
        } catch (InterruptedException exception) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Demo pause interrupted", exception);
        }
    }

    protected boolean isVisibleDemo() {
        return demoPauseMillis > 0
                && !Boolean.parseBoolean(System.getProperty("headless", "true"));
    }

    protected WebElement highlightForDemo(WebElement element) {
        if (!isVisibleDemo() || !element.isDisplayed()) {
            return element;
        }
        JavascriptExecutor scripts = (JavascriptExecutor) browser;
        scripts.executeScript("""
                const link = arguments[0];
                link.scrollIntoView({block: "center", inline: "nearest"});
                const highlight = link.animate(
                    [{outline: "4px solid #ff9800"}, {outline: "4px solid #ff9800"}],
                    {duration: 1000, iterations: Infinity});
                highlight.id = "weather-test-demo";
                """, element);
        try {
            pauseForDemo();
        } finally {
            scripts.executeScript("""
                    const highlight = arguments[0].getAnimations()
                        .find(animation => animation.id === "weather-test-demo");
                    highlight?.cancel();
                    """, element);
        }
        return element;
    }

    protected WebElement link(String container, String label) {
        return highlightForDemo(browser.findElement(By.cssSelector(container)).findElement(By.linkText(label)));
    }

    protected void assertDestination(String container, String label, String host, String path) {
        URI destination = URI.create(link(container, label).getDomProperty("href"));
        assertEquals(destination.getHost(), host, label + " host");
        assertEquals(destination.getPath().replaceFirst("/$", ""), path, label + " path");
    }

    protected void clickAndCheckPage(String container, String label, String path, String titleText) {
        link(container, label).click();
        wait.until(driver -> URI.create(driver.getCurrentUrl()).getPath()
                .replaceFirst("/$", "").equals(path));
        wait.until(ExpectedConditions.titleContains(titleText));
        assertEquals(URI.create(browser.getCurrentUrl()).getHost(), "www.weather.gov");
    }
}
