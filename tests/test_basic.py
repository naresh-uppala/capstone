def test_open_wordpress(driver):
    driver.get("https://wordpress.org/")
    assert "WordPress" in driver.title