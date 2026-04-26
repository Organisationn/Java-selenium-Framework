package com.automation.utils;

import org.testng.annotations.DataProvider;

public class DataProviderUtil {
    @DataProvider(name = "bookingData")
    public static Object[][] getData(){
        return ExcelUtil.getTestData("src/test/resources/testdata.xlsx", "Sheet1");
    }
}
