package com.BMICalculator.pages;

import java.time.Duration;
import java.util.List;
import java.util.stream.Collectors;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class BMIPage extends BasePage {

    public BMIPage(WebDriver driver) {
        super(driver);
    }

    @FindBy(id = "heightValue")
    WebElement heightField;

    @FindBy(id = "weightValue")
    WebElement weightField;

    @FindBy(id = "heightUnit")
    WebElement heightUnitDropdown;

    @FindBy(id = "weightUnit")
    WebElement weightUnitDropdown;

    @FindBy(xpath = "//button[contains(text(),'Calculate')]")
    WebElement calculateButton;

    @FindBy(id = "bmiResult") // Replace with actual ID or locator
    WebElement bmiResult;

    public void waitForPageToLoad() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(heightField));
        wait.until(ExpectedConditions.visibilityOf(weightField));
    }

    public void enterHeight(String height) {
        heightField.clear();
        heightField.sendKeys(height);
        System.out.println("Entered Height: " + height);
    }

    public void enterWeight(String weight) {
        weightField.clear();
        weightField.sendKeys(weight);
        System.out.println("Entered Weight: " + weight);
    }

    public void selectHeightUnit(String unit) {
        Select heightSelect = new Select(heightUnitDropdown);
        List<String> options = heightSelect.getOptions().stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());

        System.out.println("Available Height Units: " + options);

        if (options.contains(unit)) {
            heightSelect.selectByVisibleText(unit);
            System.out.println("Selected Height Unit: " + unit);
        } else {
       
            heightSelect.selectByIndex(0);
        }
    }

    public void selectWeightUnit(String unit) {
        Select weightSelect = new Select(weightUnitDropdown);
        List<String> options = weightSelect.getOptions().stream()
            .map(WebElement::getText)
            .collect(Collectors.toList());

        System.out.println("Available Weight Units: " + options);

        if (options.contains(unit)) {
            weightSelect.selectByVisibleText(unit);
            System.out.println("Selected Weight Unit: " + unit);
        } else {
           
            weightSelect.selectByIndex(0);
        }
    }

    public void clickCalculate() {
        calculateButton.click();
        System.out.println("Clicked Calculate Button");
    }

    public String getBMIResult() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.visibilityOf(bmiResult));
        String result = bmiResult.getText();
        System.out.println("BMI Result: " + result);
        return result;
    }
}