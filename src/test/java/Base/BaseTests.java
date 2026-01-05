package Base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import pages.HomePage;

public class BaseTests {
    private WebDriver driver;
    protected HomePage homePage;

        public void setUp(){
            driver = new ChromeDriver();
            driver.get("https://www.selenium.dev/selenium/web/formPage.html");
            homePage = new HomePage(driver);
        }
}
