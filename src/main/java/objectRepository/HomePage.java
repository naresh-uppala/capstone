package objectRepository;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class HomePage {
    WebDriver driver;

    By downloadMenu = By.linkText("Download & Extend");
    By getWordPress = By.linkText("Get WordPress");

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void hoverAndClickGetWordPress() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(downloadMenu)).perform();
        driver.findElement(getWordPress).click();
    }
}

