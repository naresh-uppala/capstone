from selenium.webdriver.common.by import By
from selenium.webdriver.common.action_chains import ActionChains

class HomePage:
    def __init__(self, driver):
        self.driver = driver
        self.download_menu = (By.LINK_TEXT, "Download & Extend")
        self.themes_option = (By.LINK_TEXT, "Themes")

    def hover_and_click_themes(self):
        actions = ActionChains(self.driver)
        download_element = self.driver.find_element(*self.download_menu)
        actions.move_to_element(download_element).perform()
        self.driver.find_element(*self.themes_option).click()
