package com.BMICalculator.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {
	public HomePage(WebDriver driver)
	{
		super(driver);
	}
	

	@FindBy(xpath="//button[contains(text(),'Start Your BMI Check')]") 
	WebElement startButton;
    		

    public void clickStartBMI() {
        startButton.click();
    }
}
