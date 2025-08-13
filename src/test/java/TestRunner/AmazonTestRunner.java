package TestRunner;

import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;
import org.junit.runner.RunWith;

@RunWith(Cucumber.class)
@CucumberOptions(
        features = {"src/test/Resources/AppFeature/search.feature"},
        glue = "StepDefenition",
        tags = "@All",
        plugin = {"pretty"}
)

public class AmazonTestRunner {

}

//