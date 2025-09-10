package ListenerClass;


import org.testng.ITestListener;
import org.testng.ITestResult;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;


import base.BaseTest;


import java.io.File;
import java.io.IOException;
import org.apache.commons.io.FileUtils;

public class ScreenshotListener implements ITestListener {
    @Override
    public void onTestFailure(ITestResult result) {
        TakesScreenshot ts = (TakesScreenshot)(BaseTest.driver);
        File src = ts.getScreenshotAs(OutputType.FILE);
        String fileName = "screenshots/" + result.getName() + ".png";
        try {
            FileUtils.copyFile(src, new File(fileName));
            System.out.println("Screenshot saved: " + fileName);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

