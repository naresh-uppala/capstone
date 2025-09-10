from selenium.webdriver.common.by import By
from selenium.webdriver.common.keys import Keys
from selenium.webdriver.support.ui import WebDriverWait
from selenium.webdriver.support import expected_conditions as EC

class PhotoDirectoryPage:
    def __init__(self, driver):
        self.driver = driver
        self.search_box = (By.XPATH, "//*[@id='wp-block-search__input-8']")
        self.search_button=(By.XPATH,"//*[@id='wp-block-search__input-8']/following::button[1]")
        self.image_results = (By.TAG_NAME, "img")

    def search_photo(self, keyword):
        search_input = WebDriverWait(self.driver, 10).until(
            EC.visibility_of_element_located(self.search_box)
        )
        search_input.clear()
        search_input.send_keys(keyword)
        self.driver.find_element(*self.search_button).click()
        #search_input.send_keys(Keys.RETURN)

    def are_images_displayed(self):
        WebDriverWait(self.driver, 10).until(
            EC.presence_of_all_elements_located(self.image_results)
        )
        images = self.driver.find_elements(*self.image_results)
        return any(img.is_displayed() for img in images)

