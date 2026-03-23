package rahulshetty.AbstractComponents;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class reusableMethods{
	WebDriver driver;
public reusableMethods(WebDriver driver) {
	this.driver=driver;
	}

public void eletobevisible(WebElement ele) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(100)) ;
	wait.until(ExpectedConditions.visibilityOf(ele));	
	
}
public void eletobeinvisible(WebElement ele) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(100)) ;
	wait.until(ExpectedConditions.invisibilityOf(ele));
}
public void eletobeclickable(WebElement ele) {
	WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(100)) ;
	wait.until(ExpectedConditions.elementToBeClickable(ele));
}
}