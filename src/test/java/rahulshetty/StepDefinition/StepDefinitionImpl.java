package rahulshetty.StepDefinition;

import java.io.IOException;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import rahulshetty.TestComponents.BaseTest;
import rahulshetty.pageObjects.HomePage;
import rahulshetty.pageObjects.LoginPage;
 
public class StepDefinitionImpl extends BaseTest {
	public LoginPage lp;
	public HomePage hp;
@Given("I navigated to LoginPage")
public void I_navigated_to_LoginPage() throws IOException{
	lp=launchapplication();
}
@When("^I log in using (.+) and (.+)$")
	public void I_log_in_using_userid_and_pword(String userid,String pword){
		hp=lp.Logindetails(userid,pword );
	
}
@Then ("productcatalaogue page should be displayed")
public void Then_productcatalaogue_page_should_be_displayed() {
	hp.hpgettitle();
}
}
