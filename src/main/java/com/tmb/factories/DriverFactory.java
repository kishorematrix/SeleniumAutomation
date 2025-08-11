package com.tmb.factories;

import java.net.MalformedURLException;
import java.net.URL;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;

import com.tmb.constants.FrameworkConstants;
import com.tmb.enums.ConfigProperties;
import com.tmb.utils.PropertyUtils;

import io.github.bonigarcia.wdm.WebDriverManager;

/**
 * Factory class to create WebDriver instances for local and remote execution
 * 
 * @author Kishore Kuttappan
 */
public final class DriverFactory {

    private DriverFactory() {}

    /**
     * Returns a WebDriver instance based on browser and version
     * 
     * @param browser browser name like chrome or firefox
     * @param version browser version
     * @return WebDriver instance
     * @throws MalformedURLException if grid URL is malformed
     */
    public static WebDriver getDriver(String browser, String version) throws MalformedURLException {

        WebDriver driver = null;
        String runmode = PropertyUtils.get(ConfigProperties.RUNMODE);

        if (browser.equalsIgnoreCase("chrome")) {
            if (runmode.equalsIgnoreCase("remote")) {
                DesiredCapabilities cap = new DesiredCapabilities();
                cap.setBrowserName("chrome");  // ✅ replaced BrowserType.CHROME
                cap.setVersion(version);
                driver = new RemoteWebDriver(new URL(PropertyUtils.get(ConfigProperties.SELENIUMGRIDURL)), cap);
            } else {
            	System.setProperty("webdriver.chrome.driver", FrameworkConstants.getChromeDriverPath());
                //WebDriverManager.chromedriver().setup();
                driver = new ChromeDriver();
            }
        } else if (browser.equalsIgnoreCase("firefox")) {
            if (runmode.equalsIgnoreCase("remote")) {
                DesiredCapabilities cap = new DesiredCapabilities();
                cap.setBrowserName("firefox");  // ✅ replaced BrowserType.FIREFOX
                cap.setVersion(version);
                driver = new RemoteWebDriver(new URL(PropertyUtils.get(ConfigProperties.SELENIUMGRIDURL)), cap);
            } else {
            	//System.setProperty("webdriver.gecko.driver", FrameworkConstants.getFirefoxDriverPath());
                WebDriverManager.firefoxdriver().setup();
                driver = new FirefoxDriver();
            }
        }

        return driver;
    }
}
