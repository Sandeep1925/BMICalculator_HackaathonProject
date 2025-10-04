package com.BMICalculator.utility;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;
 
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;
 
public class ScreenshotUtil {
	public static void takesScreenshot(WebDriver driver, String screenshotName) throws Exception
	{
		TakesScreenshot screenshot = (TakesScreenshot)driver;
		File sourceScreenshotPath = screenshot.getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss-SSS").format(new Date());
		String targetPath = System.getProperty("user.dir") + "\\screenshots\\" + screenshotName + "_"+ timestamp + ".png";
		File destinationScreenshotPath = new File(targetPath);
		FileHandler.copy(sourceScreenshotPath, destinationScreenshotPath);
		System.out.println("Screenshot Captured :" + destinationScreenshotPath);

	}
 
}