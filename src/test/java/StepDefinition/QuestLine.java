package StepDefinition;

import com.parthenon.BaseClass;
import com.parthenon.PageObjects.AdminNormalQuestPage;
import com.parthenon.PageObjects.AdminQuestLinePage;
import io.cucumber.java.PendingException;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;

public class QuestLine extends BaseClass {
    public static String questLineTitle = "Devin Quest Line Title";
    public static String questLineImagePath = "E:\\Automation\\Project\\Parthenon\\src\\test\\resources\\data\\questLine\\questLineImage.png";
    public static String questLineImageUpdatedPath = "E:\\Automation\\Project\\Parthenon\\src\\test\\resources\\data\\questLine\\questLineImageUpdated.png";

    @And("admin choose tab Quest Line")
    public void adminChooseTabQuestLine() {
        waitUntilClickable(By.xpath("//span[@class='rt-BaseTabListTriggerInner rt-TabsTriggerInner' and text()='Quest Line']")).click();
    }

    @And("admin input all Quest Line fields")
    public void adminInputAllQuestLineFields() throws InterruptedException {
        AdminQuestLinePage.enterQuestLineTitle(questLineTitle);
        AdminQuestLinePage.enterEndTime("2025", "11", "01", "23", "59");
        AdminQuestLinePage.uploadQuestLineImage(questLineImagePath);
        AdminQuestLinePage.enterQuestLineDescription("Devin Quest Line Description");
        AdminNormalQuestPage.chooseQuestStatus("ACTIVE");
    }

    @Then("admin see the quest line {string}")
    public void adminSeeTheQuestLine(String questLine) {
        waitUntilClickable(By.xpath("//span[normalize-space()='Quest Lines']")).click();
        waitUntilClickable(By.xpath("//input[@placeholder='Search Quest']")).sendKeys(questLine);
        Assert.assertTrue(waitUntilClickable(By.xpath("//span[normalize-space()='" + questLine + "']")).isDisplayed());
    }

    @When("admin click Management Quests")
    public void adminClickManagementQuests() {
        waitUntilClickable(By.xpath("//div[text()='Management Quests']")).click();
    }


    @And("admin choose tab Quest Lines")
    public void adminChooseTabQuestLines() {
        waitUntilClickable(By.xpath("//span[@class='rt-BaseTabListTriggerInner rt-TabsTriggerInner' and text()='Quest Lines']")).click();
    }

    @And("admin choose to edit created quest line")
    public void adminChooseToEditCreatedQuestLine() throws InterruptedException {
        waitUntilClickable(By.xpath("//span[normalize-space()='Quest Lines']")).click();
        waitUntilClickable(By.xpath("//input[@placeholder='Search Quest']")).sendKeys(questLineTitle);
        waitUntilClickable(By.xpath("//button[@aria-label='More options']")).click();
        waitUntilClickable(By.xpath("//span[text()='Edit']")).click();
        Thread.sleep(6000); //wait till all are loaded
    }

    @And("admin update all Quest Lines fields")
    public void adminUpdateAllQuestLinesFields() {
        AdminQuestLinePage.enterQuestLineTitle(questLineTitle + " Updated");
        AdminQuestLinePage.uploadQuestLineImage(questLineImageUpdatedPath);
        AdminQuestLinePage.enterEndTime("2026", "11", "01", "23", "59");
        AdminQuestLinePage.enterQuestLineDescription("Devin Quest Line Description Updated");
        AdminNormalQuestPage.chooseQuestStatus("DRAFT");
        AdminNormalQuestPage.clickUpdateQuest();
    }
}
