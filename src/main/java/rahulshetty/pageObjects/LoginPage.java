package rahulshetty.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import rahulshetty.AbstractComponents.reusableMethods;

public class LoginPage extends reusableMethods{
	WebDriver driver;
	HomePage hp;
public LoginPage(WebDriver driver) {
	super(driver);
	this.driver=driver;
	PageFactory.initElements(driver, this);
}
@FindBy(id="userEmail")
WebElement userid;
@FindBy(id="userPassword")
WebElement password;
@FindBy(id="login")
WebElement submitbtn;


public HomePage Logindetails(String uname,String pword) {
	eletobevisible(userid);
	userid.sendKeys(uname);
	password.sendKeys(pword);
	submitbtn.click();
	//hp=new HomePage(driver);
	return new HomePage(driver);
}
public void goTo() {
	driver.get("https://rahulshettyacademy.com/client/#/auth/login");
}

}
