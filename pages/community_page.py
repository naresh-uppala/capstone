from selenium.webdriver.common.by import By

class CommunityPage:
    def __init__(self, driver):
        self.driver = driver
        #self.community_link = (By.LINK_TEXT, "Community")

        self.community_link = (By.XPATH, "//*[@id='modal-1-content']/ul/li[6]/button")

       # self.photo_directory_link = (By.LINK_TEXT, "Photo Directory")

        self.photo_directory_link = (By.XPATH, "//*[@id='modal-1-content']/ul/li[6]/ul/li[2]/a")

    def navigate_to_photo_directory(self):
        self.driver.find_element(*self.community_link).click()
        self.driver.find_element(*self.photo_directory_link).click()
