package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.automation.base.BasePage;

public class FlightsPage extends BasePage{
    public FlightsPage(WebDriver driver){
        super(driver);
    }

    public void clickChooseFlight(String flightNumber){
        By locator= By.xpath("//form[@name='" + flightNumber + "']/../td/input[@value='Choose This Flight']");
        clickElement(locator);
    }
}
