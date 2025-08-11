package com.tmb.factories;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.tmb.constants.FrameworkConstants;
import com.tmb.driver.DriverManager;
import com.tmb.enums.WaitStrategy;

public final class ExplicitWaitFactory {

    private ExplicitWaitFactory() {}

    public static WebElement performExplicitWait(WaitStrategy waitstrategy, By by) {
        WebElement element = null;
        WebDriverWait wait = new WebDriverWait(DriverManager.getDriver(), Duration.ofSeconds(FrameworkConstants.getExplicitwait()));

        switch (waitstrategy) {
            case CLICKABLE:
                element = wait.until(ExpectedConditions.elementToBeClickable(by));
                scrollIntoView(element);
                break;
            case PRESENCE:
                element = wait.until(ExpectedConditions.presenceOfElementLocated(by));
                break;
            case VISIBLE:
                element = wait.until(ExpectedConditions.visibilityOfElementLocated(by));
                break;
            case NONE:
                element = DriverManager.getDriver().findElement(by);
                break;
        }
        return element;
    }

    private static void scrollIntoView(WebElement element) {
        ((JavascriptExecutor) DriverManager.getDriver())
            .executeScript("arguments[0].scrollIntoView({block: 'center', inline: 'nearest'});", element);
    }
}
