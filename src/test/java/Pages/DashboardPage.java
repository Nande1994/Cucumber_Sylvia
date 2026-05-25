package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

import static org.openqa.selenium.support.ui.ExpectedConditions.visibilityOf;

public class DashboardPage {

    WebDriver driver;

    @FindBy(xpath = "//*[@id=\"app-main-content\"]/section/div[1]/h2")
    WebElement DashboardHeading_xpath;

    @FindBy(id = "login-email")
    WebElement loginEmail_Id;
    @FindBy(id = "login-password")
    WebElement loginPassword_Id;
    @FindBy(id = "login-submit")
    WebElement loginSubmit_Id;

    public DashboardPage(WebDriver driver) {
        this.driver = driver;
    }
        @FindBy(xpath = "//*[@id='app-main-content']/section/div[1]/h2")
        WebElement dashboardHeading_xpath;

    public void verifyDashboardPage() {
        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOf(dashboardHeading_xpath));
        assert dashboardHeading_xpath.isDisplayed();
    }
    }

