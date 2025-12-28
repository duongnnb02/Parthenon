package com.parthenon.PageObjects;
import com.parthenon.BaseClass;
import org.openqa.selenium.By;

public class AdminNormalQuestPage extends BaseClass{
    public static String questTitle = "//input[@placeholder='Enter quest title']";
    public static String questDescription = "//textarea[@placeholder='Enter quest description']";
    public static String questIcon = "//span[text()='Select']";
    public static String questPartners = "//label[text()='Partners']/following-sibling::*";
    public static String questRecurringType = "//label[text()='Recurring Type ']/following-sibling::*";
    public static String questType = "//label[text()='Quest Type ']/following-sibling::*";
    public static String questBadge = "//label[text()='Badge']/following-sibling::*";
    public static String XPReward = "//input[@placeholder='Enter XP reward']";
    public static String questLine = "//label[text()='Select Quest Line']/following-sibling::*";
    public static String questStatus = "//label[text()='Status']/following-sibling::*";
    public static String createQuestButton = "//span[normalize-space()='Create Quest']";
    public static String updateQuestButton = "//span[normalize-space()='Update Quest']";

    public static void enterQuestTitle(String title) {
        waitUntilClickable(By.xpath(questTitle)).sendKeys(title);
    }

    public static void enterQuestDescription(String description) {
        waitUntilClickable(By.xpath(questDescription)).sendKeys(description);
    }

    public static void chooseQuestIcon() {
        waitUntilClickable(By.xpath(questIcon)).click();
        waitUntilClickable(By.xpath("//img[@alt='770369bb-a925-4efc-a256-4406398f3c9c']")).click();
    }

    public static void choosePartner(String partner) {
        waitUntilClickable(By.xpath(questPartners)).click();
        waitUntilClickable(By.xpath("//option[text()='" + partner + "']")).click();
    }

    public static void chooseRecurringType(String recurringType) {
        waitUntilClickable(By.xpath(questRecurringType)).click();
        waitUntilClickable(By.xpath("//option[text()='" + recurringType + "']")).click();
    }

    public static void chooseQuestType(String type) {
        waitUntilClickable(By.xpath(questType)).click();
        waitUntilClickable(By.xpath("//option[text()='" + type + "']")).click();
        waitUntilClickable(By.xpath("//input[@placeholder='Minimum number of transactions']")).sendKeys("1");
    }

    public static void chooseBadge(String badge) {
        waitUntilClickable(By.xpath(questBadge)).click();
        waitUntilClickable(By.xpath("//option[text()='" + badge + "']")).click();
    }

    public static void chooseCategory(String category) {
        waitUntilClickable(By.xpath("//span[text()='" + category + "']")).click();
    }

    public static void chooseTag(String tag) {
        waitUntilClickable(By.xpath("//span[text()='" + tag + "']")).click();
    }

    public static void enterXPReward(String XP) {
        waitUntilClickable(By.xpath(XPReward)).sendKeys(XP);
    }

    public static void enterStartTime(String year, String month, String day, String hours, String minutes) {
        waitUntilClickable(By.xpath("(//span[@aria-label='Year'])[1]")).sendKeys(year);
        waitUntilClickable(By.xpath("(//span[@aria-label='Month'])[1]")).sendKeys(month);
        waitUntilClickable(By.xpath("(//span[@aria-label='Day'])[1]")).sendKeys(day);
        waitUntilClickable(By.xpath("(//span[@aria-label='Hours'])[1]")).sendKeys(hours);
        waitUntilClickable(By.xpath("(//span[@aria-label='Minutes'])[1]")).sendKeys(minutes);
    }

    public static void enterEndTime(String year, String month, String day, String hours, String minutes) {
        waitUntilClickable(By.xpath("(//span[@aria-label='Year'])[2]")).sendKeys(year);
        waitUntilClickable(By.xpath("(//span[@aria-label='Month'])[2]")).sendKeys(month);
        waitUntilClickable(By.xpath("(//span[@aria-label='Day'])[2]")).sendKeys(day);
        waitUntilClickable(By.xpath("(//span[@aria-label='Hours'])[2]")).sendKeys(hours);
        waitUntilClickable(By.xpath("(//span[@aria-label='Minutes'])[2]")).sendKeys(minutes);
    }

    public static void chooseQuestLine(String line) {
        waitUntilClickable(By.xpath(questLine)).click();
        waitUntilClickable(By.xpath("//option[text()='" + line + "']")).click();
    }

    public static void chooseQuestStatus(String status) {
        waitUntilClickable(By.xpath(questStatus)).click();
        waitUntilClickable(By.xpath("//option[text()='" + status + "']")).click();
    }

    public static void clickCreateQuest() {
        waitUntilClickable(By.xpath(createQuestButton)).click();
    }

    public static void clickUpdateQuest() {
        waitUntilClickable(By.xpath(updateQuestButton)).click();
    }
}
