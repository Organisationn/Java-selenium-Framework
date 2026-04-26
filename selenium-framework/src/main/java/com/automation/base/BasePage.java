package com.automation.base;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BasePage {
    protected WebDriver driver;
    private WebDriverWait wait;

    public BasePage(WebDriver driver){
        this.driver=driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

   protected WebElement waitForElement(By locator){
    return wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
   }
   protected void clickElement(By locator){
    wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
   }
   protected void enterText(By locator, String text){
    waitForElement(locator).sendKeys(text);
   }
   protected void selectByValue(By locator,String  value){
    Select  sct = new Select(waitForElement(locator));
    sct.selectByValue(value);
   }
}
