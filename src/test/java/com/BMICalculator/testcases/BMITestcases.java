package com.BMICalculator.testcases;

import org.testng.annotations.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import com.BMICalculator.base.BrowserFactory;
import com.BMICalculator.pages.HomePage;
import com.BMICalculator.pages.BMIPage;
import com.BMICalculator.utility.ExcelUtility;
import com.BMICalculator.utility.ScreenshotUtil;


import java.io.IOException;

public class BMITestcases extends BrowserFactory {

    private static final Logger logger = LogManager.getLogger(BMITestcases.class);

    @DataProvider(name = "ValidData")
    public Object[][] getValidData() throws IOException {
        logger.info("Fetching valid test data from Excel.");
        return ExcelUtility.readExcelDataByTestType(
            p.getProperty("testDataPath"),
            p.getProperty("testDataSheet"),
            "valid"
        );
    }

    @DataProvider(name = "NegativeData")
    public Object[][] getNegativeData() throws IOException {
        logger.info("Fetching negative test data from Excel.");
        return ExcelUtility.readExcelDataByTestType(
            p.getProperty("testDataPath"),
            p.getProperty("testDataSheet"),
            "negative"
        );
    }

    @DataProvider(name = "ZeroData")
    public Object[][] getZeroData() throws IOException {
        logger.info("Fetching zero test data from Excel.");
        return ExcelUtility.readExcelDataByTestType(
            p.getProperty("testDataPath"),
            p.getProperty("testDataSheet"),
            "zero"
        );
    }

    @DataProvider(name = "NonNumericData")
    public Object[][] getNonNumericData() throws IOException {
        logger.info("Fetching non-numeric test data from Excel.");
        return ExcelUtility.readExcelDataByTestType(
            p.getProperty("testDataPath"),
            p.getProperty("testDataSheet"),
            "nonNumeric"
        );
    }

    @DataProvider(name = "EmptyData")
    public Object[][] getEmptyData() throws IOException {
        logger.info("Fetching empty test data from Excel.");
        return ExcelUtility.readExcelDataByTestType(
            p.getProperty("testDataPath"),
            p.getProperty("testDataSheet"),
            "empty"
        );
    }

    @Test(dataProvider = "ValidData", groups = {"bmi", "valid"})
    public void testValidBMI(String height, String heightUnit, String weight, String weightUnit, String testType) {
        runBMIFlow(height, heightUnit, weight, weightUnit, testType);
    }

    @Test(dataProvider = "NegativeData", groups = {"bmi", "negative"})
    public void testNegativeBMI(String height, String heightUnit, String weight, String weightUnit, String testType) {
        runBMIFlow(height, heightUnit, weight, weightUnit, testType);
    }

    @Test(dataProvider = "ZeroData", groups = {"bmi", "zero"})
    public void testZeroBMI(String height, String heightUnit, String weight, String weightUnit, String testType) {
        runBMIFlow(height, heightUnit, weight, weightUnit, testType);
    }

    @Test(dataProvider = "NonNumericData", groups = {"bmi", "nonNumeric"})
    public void testNonNumericBMI(String height, String heightUnit, String weight, String weightUnit, String testType) {
        runBMIFlow(height, heightUnit, weight, weightUnit, testType);
    }

    @Test(dataProvider = "EmptyData", groups = {"bmi", "empty"})
    public void testEmptyBMI(String height, String heightUnit, String weight, String weightUnit, String testType) {
        runBMIFlow(height, heightUnit, weight, weightUnit, testType);
    }

    public void runBMIFlow(String height, String heightUnit, String weight, String weightUnit, String testType) {
        logger.info("Starting BMI test case: {}", testType);
        driver.get(p.getProperty("appurl"));
        logger.info("Navigated to BMI Calculator page.");

        HomePage home = new HomePage(driver);
        home.clickStartBMI();
        logger.info("Clicked on Start BMI button.");

        BMIPage bmi = new BMIPage(driver);
        bmi.waitForPageToLoad();
        logger.info("BMI page loaded successfully.");

        logger.info("Input - Height: {} {}, Weight: {} {}", height, heightUnit, weight, weightUnit);

        bmi.selectHeightUnit(heightUnit);
        bmi.selectWeightUnit(weightUnit);
        bmi.enterHeight(height);
        bmi.enterWeight(weight);
        bmi.clickCalculate();
        logger.info("Clicked on Calculate button.");

        String result = bmi.getBMIResult();
        logger.info("BMI Result for {}: {}", testType, result);

        try {
            ScreenshotUtil.takesScreenshot(driver, "BMI_" + testType);
            logger.info("Screenshot captured for test type: {}", testType);
        } catch (Exception e) {
            logger.error("Error during screenshot capture for [{}]: {}", testType, e.getMessage());
            try {
                ScreenshotUtil.takesScreenshot(driver, "BMI_" + testType + "_Error");
                logger.info("Error screenshot captured for test type: {}", testType);
            } catch (Exception ex) {
                logger.error("Failed to capture error screenshot: {}", ex.getMessage());
            }
        }
    }
    
    

    @AfterClass
    public void tearDown() {
        if (driver != null) {
            driver.quit();
            logger.info("Browser closed after test execution.");
        }
    }
}