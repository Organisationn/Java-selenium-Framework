package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import com.automation.base.BasePage;

public class PurchasePage extends BasePage{
    public PurchasePage(WebDriver driver){
        super(driver);
    }

    By name = By.id("inputName");
    By address = By.id("address");
    By city = By.id("city");
    By state = By.id("state");
    By zipCode = By.id("zipCode");
    By cardNumber = By.id("creditCardNumber");
    By cardMonth = By.id("creditCardMonth");
    By cardYear = By.id("creditCardYear");
    By nameOnCard = By.id("nameOnCard");
    By btnPurchaseFlight = By.cssSelector("input[value='Purchase Flight']");

    public void fillPassengerDetails(String nameVal,String addressVal, String cityVal,String stateVal,String zipVal,String cardNum,String month,String year, String cardName){
        enterText(name, nameVal);
        enterText(address,addressVal);
        enterText(city,cityVal);
        enterText(state,stateVal);
        enterText(zipCode,zipVal);
        enterText(cardNumber, cardNum);
        enterText(cardMonth,month);
        enterText(cardYear, year);
        enterText(nameOnCard,cardName);
    }
    public void clickPurchaseFlight(){
        clickElement(btnPurchaseFlight);
    }
}
