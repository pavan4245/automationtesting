package rahulshetty.Featurefiles;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;
@CucumberOptions(features="src/test/java/rahulshetty/Featurefiles",glue="rahulshetty.StepDefinition",
monochrome=true,plugin="html:reports/cucumber.html")
public class TestRunner extends AbstractTestNGCucumberTests{

}
