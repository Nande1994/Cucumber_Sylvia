package Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    @FindBy(xpath = "//span[normalize-space()='Access Learning Materials']")
    WebElement loginHeading;

    @FindBy(id="login-email")
    WebElement loginEmail_Id;
    @FindBy(id="login-password")
    WebElement loginPassword_Id;
    @FindBy(id="login-submit")
    WebElement loginSubmit_Id;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void  VerifyloginPageIsDisplayed() {

        new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.elementToBeClickable(loginHeading));
        assert loginHeading.isDisplayed();
    }
public void enterEmail(String email) {
        loginEmail_Id.sendKeys(email);

    }
    public void enterPassword(String password) {
        loginPassword_Id.sendKeys(password);

    }
    public void clickLoginBtn() {
        loginSubmit_Id.click();
    }

}
