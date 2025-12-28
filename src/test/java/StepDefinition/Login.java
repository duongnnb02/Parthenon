package StepDefinition;

import com.parthenon.BaseClass;
import com.parthenon.Utils.PropertiesUtil;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;

import java.io.IOException;
import java.util.Properties;

public class Login extends BaseClass {
    @When("user has wallet connected")
    public void userHasWalletConnected() throws IOException {
        Properties properties = PropertiesUtil.loadApplicationProperties();
        String parthenon_url = properties.get("parthenon.url").toString();
        driver.get(parthenon_url);
        Assert.assertTrue(waitUntilClickable(By.xpath("//img[@alt='user avatar']")).isDisplayed());
    }

    @When("admin has wallet connected")
    public void adminHasWalletConnected() throws IOException {
        Properties properties = PropertiesUtil.loadApplicationProperties();
        String admin_url = properties.get("admin.url").toString();
        driver.get(admin_url);
        Assert.assertTrue(waitUntilClickable(By.xpath("//img[@alt='Avatar']")).isDisplayed());
    }

    @Then("user logins successfully")
    public void userLoginsSuccessfully() {
        String XP = waitUntilClickable(By.xpath("//div[@class='text-gold-100 font-neue']")).getText();
        int xpValue = Integer.parseInt(XP);
        Assert.assertTrue(xpValue > 0);
    }

    @Then("admin logins successfully")
    public void adminLoginsSuccessfully() {
        Assert.assertTrue(waitUntilClickable(By.xpath("//span[text()='Username']")).isDisplayed());
    }
}
