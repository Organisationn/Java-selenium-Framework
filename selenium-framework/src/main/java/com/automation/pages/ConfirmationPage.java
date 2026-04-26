package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.automation.base.BasePage;

public class ConfirmationPage extends BasePage{

    public ConfirmationPage(WebDriver driver){
        super(driver);
    }

    By successMsg = By.tagName("h1");
    By confirmationId = By.xpath("//td[text()=\"Id\"]/following-sibling::td");

    public String getSuccessMessage(){
        return waitForElement(successMsg).getText();
    }
    public String getConfirmationId(){
        return waitForElement(confirmationId).getText();
    }
}
