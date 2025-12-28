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

public class NormalQuest extends BaseClass {
    public static String questTitle = "Devin Title";
    @When("admin clicks Quests")
    public void userClickQuest() {
        waitUntilClickable(By.xpath("//span[normalize-space()='Quests']/preceding-sibling::*")).click();
    }

    @And("admin choose tab Normal Quest")
    public void adminChooseTabNormalQuest() {
        waitUntilClickable(By.xpath("//span[@class='rt-BaseTabListTriggerInner rt-TabsTriggerInner' and text()='Normal Quest']")).click();
    }

    @And("admin input all Normal Quest fields")
    public void userInputAllFields() throws InterruptedException {
        AdminNormalQuestPage.enterQuestTitle(questTitle);
        AdminNormalQuestPage.enterQuestDescription("Devin Description");
        AdminNormalQuestPage.chooseQuestIcon();
        AdminNormalQuestPage.choosePartner("Abel Finance");
        AdminNormalQuestPage.chooseRecurringType("DAILY");
        AdminNormalQuestPage.chooseQuestType("Transactions");
        AdminNormalQuestPage.chooseBadge("None");
        AdminNormalQuestPage.chooseCategory("Deposit");
        AdminNormalQuestPage.chooseTag("Games");
        AdminNormalQuestPage.enterXPReward("00");
        AdminNormalQuestPage.enterStartTime("2025", "11", "1", "00", "10");
        AdminNormalQuestPage.enterEndTime("2025", "11", "1", "23", "10");
        AdminNormalQuestPage.chooseQuestLine("Getting Started");
        AdminNormalQuestPage.chooseQuestStatus("ACTIVE");
    }
    @And("admin click Create button")
    public void userClickCreateButton() {
        AdminNormalQuestPage.clickCreateQuest();
    }

    @Then("admin see the normal quest created")
    public void userSeeTheNormalQuestCreated() {
        waitUntilClickable(By.xpath("//span[normalize-space()='Normal Quests']")).click();
        waitUntilClickable(By.xpath("//input[@placeholder='Search Quest']")).sendKeys(questTitle);
        Assert.assertTrue(waitUntilClickable(By.xpath("//span[normalize-space()='" + questTitle + "']")).isDisplayed());
    }

    @When("user click Parthenon")
    public void userClickParthenon() {
        waitUntilClickable(By.xpath("//div[@class='absolute overflow-hidden'][1]")).click();
        waitUntilClickable(By.xpath("(//span[text()='ENTER PARTHENON'])[2]")).click();
    }

    @And("user click Quests")
    public void userClickQuests() {
        driver.get("https://parthenon-staging-website.vercel.app/quests");
    }

    @And("admin click Update Quest button")
    public void adminClickUpdateQuestButton() {
        AdminNormalQuestPage.clickUpdateQuest();
    }
}
