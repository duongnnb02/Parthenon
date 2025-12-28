package com.parthenon.PageObjects;

import com.parthenon.BaseClass;
import org.openqa.selenium.By;

public class AdminQuestLinePage extends BaseClass {
    public static String questLineTitle = "//input[@placeholder='Enter quest title']";
    public static String questLineDescription = "//textarea[@placeholder='Enter quest description']";
    public static String questLineImage = "//input[@type='file']";


    public static void enterQuestLineTitle(String title) {
        waitUntilClickable(By.xpath(questLineTitle)).clear();
        waitUntilClickable(By.xpath(questLineTitle)).sendKeys(title);
    }

    public static void enterQuestLineDescription(String description) {
        waitUntilClickable(By.xpath(questLineDescription)).clear();
        waitUntilClickable(By.xpath(questLineDescription)).sendKeys(description);
    }

    public static void enterEndTime(String year, String month, String day, String hours, String minutes) {
        waitUntilClickable(By.xpath("(//span[@aria-label='Year'])[1]")).sendKeys(year);
        waitUntilClickable(By.xpath("(//span[@aria-label='Month'])[1]")).sendKeys(month);
        waitUntilClickable(By.xpath("(//span[@aria-label='Day'])[1]")).sendKeys(day);
        waitUntilClickable(By.xpath("(//span[@aria-label='Hours'])[1]")).sendKeys(hours);
        waitUntilClickable(By.xpath("(//span[@aria-label='Minutes'])[1]")).sendKeys(minutes);
    }

    public static void uploadQuestLineImage(String file) {
        uploadImage(By.xpath(questLineImage), file);
    }
}
