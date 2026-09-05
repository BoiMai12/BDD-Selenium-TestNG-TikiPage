package com.automation.selenium;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.Collections;
import java.util.List;

public class SeleniumActions {

    protected WebDriver webDriver;
    protected WebDriverWait wait;

    public SeleniumActions(WebDriver webDriver) {
        this.webDriver = webDriver;
        this.wait = new WebDriverWait(webDriver, Duration.ofSeconds(30));
    }

    public void openUrl(String url) {
        webDriver.get(url);
    }

    public WebElement findElement(By locator) {
        return webDriver.findElement(locator);
    }

    public List<WebElement> findElements(By locator) {
        return webDriver.findElements(locator);
    }

    public WebElement waitForVisible(By locator) {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    public List<WebElement> waitForAllVisible(By locator) {
        try {
            return wait.until(
                    ExpectedConditions.visibilityOfAllElementsLocatedBy(locator)
            );
        } catch (TimeoutException e) {
            return Collections.emptyList();
        }
    }

    public WebElement waitForClickable(By locator) {
        return wait.until(ExpectedConditions.elementToBeClickable(locator));
    }

    public void click(By locator) {
        waitForClickable(locator).click();
    }

    public void sendKeys(By locator, String text) {
        WebElement element = waitForVisible(locator);

        element.clear();
        element.sendKeys(text);
    }

    public boolean isDisplayed(By locator) {
        try {
            return waitForVisible(locator).isDisplayed();
        } catch (TimeoutException e) {
            return false;
        }
    }

    public String getText(By locator) {
        return waitForVisible(locator)
                .getText()
                .trim();
    }

    public int getElementCount(By locator) {
        return findElements(locator).size();
    }

    public void scrollDownByPercentage(double percentage) {
        JavascriptExecutor js = (JavascriptExecutor) webDriver;
        Long screenHeight = (Long) js.executeScript("return window.innerHeight;");
        long pixels = Math.round(screenHeight * percentage);
        js.executeScript("window.scrollBy(0, arguments[0]);", pixels);
    }

    public void scrollToElement(By locator) {
        WebElement element = waitForVisible(locator);
        JavascriptExecutor js = (JavascriptExecutor) webDriver;
        js.executeScript(
                "arguments[0].scrollIntoView({block: 'center'});", element
        );
    }
}