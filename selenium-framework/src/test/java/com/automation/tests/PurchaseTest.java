package com.automation.tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.automation.pages.ConfirmationPage;
import com.automation.pages.FlightsPage;
import com.automation.pages.HomePage;
import com.automation.pages.PurchasePage;
import com.automation.utils.DataProviderUtil;

public class PurchaseTest extends BaseTest{
    @Test(dataProvider = "bookingData",dataProviderClass = DataProviderUtil.class)
    public void testFlightBooking(String name,String address, String city,String state,String zip,String cardNum,String month,String year, String cardName){
        HomePage home = new HomePage(driver);
        FlightsPage flight = new FlightsPage(driver);
        PurchasePage purchase = new PurchasePage(driver);
        ConfirmationPage confirm = new ConfirmationPage(driver);
        home.selectCities();
        home.clickFindFlights();
        flight.clickChooseFlight("VA43");

        //Read data from excel and fill the form
        // String[] data = ExcelUtil.getTestData("src/test/resources/testdata.xlsx", "Sheet1");
        purchase.fillPassengerDetails(name,address,city,state,zip,cardNum,month,year,cardName);
        purchase.clickPurchaseFlight();

        //Assertions
        String message =confirm.getSuccessMessage();
        Assert.assertEquals(message,"Thank you for your purchase today!");
        String confId = confirm.getConfirmationId();
        System.out.println("Confirmation ID: " + confId);
    }
}