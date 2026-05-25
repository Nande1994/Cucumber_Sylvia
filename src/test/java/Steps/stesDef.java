package Steps;
import Pages.LoginPage;
import Pages.DashboardPage;
import io.cucumber.java.After;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;

import org.openqa.selenium.chrome.ChromeDriver;

public class stesDef  extends  Base{
    LoginPage loginPage;
    DashboardPage dashboardPage;

    @Given("i am on the login page")
    public void i_am_on_the_login_page() {
        homePage.clickLoginBtn();
    }
    @And("I enter email (.*)$")
    public void i_enter_emailemail(String email)  {
    loginPage.enterEmail(email);
    }
    @And("I enter password (.*)$")
    public void i_enter_password(String password) throws InterruptedException {
loginPage.enterPassword(password);
    }
    @When("I click login button")
    public void i_click_login_button() throws InterruptedException {
loginPage.clickLoginBtn();

    }
    @Then("i should be logged in successfully")
    public void i_should_be_logged_in_successfully() {
        dashboardPage.verifyDashboardPageIsDisplayed();
    }
    @After
    public void closeBrowser() {
    }
    @And("I click mobile automation")
    public void iClickMobileAutomation() {

    }
}