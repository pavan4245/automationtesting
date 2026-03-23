package rahulshetty.pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

import rahulshetty.AbstractComponents.reusableMethods;

public class HomePage extends reusableMethods {
WebDriver driver;
	public HomePage(WebDriver driver) {
		super(driver);
this.driver=driver;	
PageFactory.initElements(driver, this);
}
	
	public void hpgettitle() {
		System.out.println(driver.getTitle());
	}
}