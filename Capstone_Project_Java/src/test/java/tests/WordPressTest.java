package tests;

import base.BaseTest;
import objectRepository.HomePage;

import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.annotations.Test;

public class WordPressTest extends BaseTest {

    @Test
    public void verifyTitleAndNavigation() {
        driver.get("https://wordpress.org/");
        Assert.assertEquals(driver.getTitle(), "Blog Tool, Publishing Platform, and CMS — WordPress.org");

        HomePage home = new HomePage(driver);
        home.hoverAndClickGetWordPress();

        String heading = driver.findElement(By.tagName("h1")).getText();
        Assert.assertEquals(heading, "Get WordPress");
        
        driver.quit();
    }
    
    
  
    
    
    
    
    
}
