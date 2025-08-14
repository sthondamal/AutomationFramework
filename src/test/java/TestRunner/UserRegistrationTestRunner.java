package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/Resources/AppFeature/UserRegistration.feature"},
        glue = {"StepDefenition"},
        tags = "",
        plugin = {"pretty",
                    "json:target/MyReports/report.json",
                    "junit:target/MyReports/report.xml"
                    }
)

public class UserRegistrationTestRunner {

}
