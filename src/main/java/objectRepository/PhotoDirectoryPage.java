package objectRepository;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class PhotoDirectoryPage {
    WebDriver driver;

    By searchBox = By.xpath("//*[@id='wp-block-search__input-8']");
    By searchButton = By.xpath("//*[@id='wp-block-search__input-8']/following::button[1]");
    By imageResults = By.tagName("img");

    public PhotoDirectoryPage(WebDriver driver) {
        this.driver = driver;
    }

    public void searchPhoto(String keyword) {
        driver.findElement(searchBox).sendKeys(keyword);
        
        driver.findElement(searchButton).click();
    }

    public boolean areImagesDisplayed() {
        List<WebElement> images = driver.findElements(imageResults);
        System.out.println("no of Images"+images.size());
        return images.size() > 0 && images.get(0).isDisplayed();
    }
}

