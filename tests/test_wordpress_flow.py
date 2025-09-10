import pytest
from pages.base_page import BasePage
from pages.home_page import HomePage
from pages.community_page import CommunityPage
from pages.photo_directory_page import PhotoDirectoryPage

@pytest.mark.usefixtures("driver")
class TestWordPressFlow:

    def test_title_and_get_wordpress(self, driver):
        driver.get("https://wordpress.org/")
        base = BasePage(driver)
        assert "WordPress" in base.get_title()

       # home = HomePage(driver)
        #home.hover_and_click_get_wordpress()

        heading = driver.find_element("tag name", "h1").text
        assert heading == "Get WorkPress"

    def test_photo_search(self, driver):
        driver.get("https://wordpress.org/")
        community = CommunityPage(driver)
        community.navigate_to_photo_directory()

        photo_page = PhotoDirectoryPage(driver)
        photo_page.search_photo("sunset")
        assert photo_page.are_images_displayed()
