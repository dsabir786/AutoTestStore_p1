package Pages;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Pages {

	WebDriver driver;
	WebDriverWait wait;
	
	public Pages() {
		this.driver=driver;
		this.wait=new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}
	
	public void Click(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		element.click();
	}
	
	public void type(WebElement element,String value) {
		wait.until(ExpectedConditions.visibilityOf(element));
		element.clear();
		element.sendKeys(value);
	}
	
	public String getText(WebElement ele) {
		wait.until(ExpectedConditions.visibilityOf(ele));
		return ele.getText();
	}
	public boolean isDisplayed(WebElement element) {
		try {
		wait.until(ExpectedConditions.visibilityOf(element));
		return element.isDisplayed();
		}
		catch (Exception e) {
			return false;
		}
				
	}
	public void MouseAction(WebElement element) {
		wait.until(ExpectedConditions.elementToBeClickable(element));
		Actions act = new Actions(driver);
		act.moveToElement(element).perform();
	}
	public void SafeClick(WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(element)));
		element.click();
	}
}
