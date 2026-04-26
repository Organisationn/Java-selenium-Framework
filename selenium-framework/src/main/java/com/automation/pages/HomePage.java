package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.automation.base.BasePage;

public class HomePage extends BasePage{
    public HomePage(WebDriver driver){
        super(driver);
    }

    By ddDepartureCity = By.name("fromPort");
    By ddDesctinationCity = By.name("toPort");
    By btnFindFlights = By.cssSelector("input[value='Find Flights']");

    public void selectCities(){
        selectByValue(ddDepartureCity,"Boston");
        selectByValue(ddDesctinationCity,"New York");
    }
    public void clickFindFlights(){
        clickElement(btnFindFlights);
    }
}
