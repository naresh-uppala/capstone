package objectRepository;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CommunityPage {
    WebDriver driver;

   // By communityLink = By.linkText("Community");
    
    By communityLink1=By.xpath("//*[@id='modal-1-content']/ul/li[6]/button");
    
   // By photoDirectoryLink = By.linkText("Photo Directory");
    
    By photoDirectoryLink = By.xpath("//*[@id='modal-1-content']/ul/li[6]/ul/li[2]/a");

    public CommunityPage(WebDriver driver) {
        this.driver = driver;
    }

    public void navigateToPhotoDirectory() {
        driver.findElement(communityLink1).click();
        driver.findElement(photoDirectoryLink).click();
    }
}

