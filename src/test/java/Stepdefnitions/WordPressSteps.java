package Stepdefnitions;

import io.cucumber.java.en.*;
import objectRepository.CommunityPage;
import objectRepository.HomePage;
import objectRepository.PhotoDirectoryPage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;

public class WordPressSteps {
    WebDriver driver;
    HomePage home;
    CommunityPage community;
    PhotoDirectoryPage photoPage;

    @Given("I launch the WordPress homepage")
    public void launchHomePage() {
        driver = new ChromeDriver();
        driver.get("https://wordpress.org/");
        home = new HomePage(driver);
    }

    @When("I hover on Download & Extend and click Get WordPress")
    public void hoverAndClick() {
        home.hoverAndClickGetWordPress();
    }

    @Then("I should see the heading {string}")
    public void verifyHeading(String expectedHeading) {
        String actualHeading = driver.findElement(By.tagName("h1")).getText();
        Assert.assertEquals(actualHeading, expectedHeading);
        driver.quit();
    }

    @Given("I navigate to Photo Directory")
    public void navigateToPhotoDirectory() {
        driver = new ChromeDriver();
        driver.get("https://wordpress.org/");
        community = new CommunityPage(driver);
        community.navigateToPhotoDirectory();
        photoPage = new PhotoDirectoryPage(driver);
    }

    @When("I search for {string}")
    public void searchForPhoto(String keyword) {
        photoPage.searchPhoto(keyword);
    }

    @Then("I should see image results")
    public void verifyImagesDisplayed() {
        Assert.assertTrue(photoPage.areImagesDisplayed());
        driver.quit();
    }
}

