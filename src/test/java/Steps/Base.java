package Steps;

import Pages.DashboardPage;
import Pages.HomePage;
import Pages.LoginPage;
import Utils.BrowserFactory;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import static Utils.BrowserFactory.startBrowser;

public class Base {

    BrowserFactory browserFactory = new BrowserFactory();
    final WebDriver driver = startBrowser("chrome", "https://ndosisimplifiedautomation.vercel.app/");
    HomePage homePage = PageFactory.initElements(driver, HomePage.class);
    LoginPage loginPage = PageFactory.initElements(driver, LoginPage.class);
    DashboardPage dashboardPage = PageFactory.initElements(driver, DashboardPage.class);

}

