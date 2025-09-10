package Runner;
import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
    features = "C:\\Users\\DELL\\eclipse-workspace\\Capstone_Project_Java\\Features",
    glue = "Stepdefnitions",
    plugin = {"pretty", "html:target/cucumber-reports"},
    tags = "@Test"
)
public class TestRunner extends AbstractTestNGCucumberTests {}

