package Test;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Pages.Pages;

public class TC_ValidLogin_1 extends TestBase{

	@Test
	void Login_1() {
		driver.findElement(By.linkText("Login or register")).click();
	}
	@Test
	void Register_1() throws InterruptedException {
		Pages pb = new Pages();
		driver.findElement(By.linkText("Login or register")).click();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,400)");
		driver.findElement(By.xpath("(//button[@class=\"btn btn-orange pull-right\"])[1]")).click();
		js.executeScript("window.scrollBy(0,200)");
		WebElement element = driver.findElement(By.id("AccountFrm_firstname"));
		pb.type(element, "john");
		driver.findElement(By.id("AccountFrm_lastname")).sendKeys("wick");
		driver.findElement(By.id("AccountFrm_email")).sendKeys("wick@gmail.com");
		driver.findElement(By.id("AccountFrm_telephone")).sendKeys("766745776");
		driver.findElement(By.id("AccountFrm_fax")).sendKeys("6444767");
		js.executeScript("window.scrollBy(0,200)");
		driver.findElement(By.id("AccountFrm_company")).sendKeys("capgemini");
		driver.findElement(By.id("AccountFrm_address_1")).sendKeys("#7678");
		driver.findElement(By.id("AccountFrm_address_2")).sendKeys("kadubensanalli");
		driver.findElement(By.id("AccountFrm_city")).sendKeys("bangalore");
		WebElement ele2=driver.findElement(By.id("AccountFrm_country_id"));
		Select sel = new Select(ele2);
		sel.selectByIndex(99);     	
		driver.findElement(By.id("AccountFrm_postcode")).sendKeys("513021");
		Thread.sleep(5000);
		WebElement ele = driver.findElement(By.id("AccountFrm_zone_id"));	
		Select sele = new Select(ele);
	    sele.selectByIndex(2);
	    driver.findElement(By.id("AccountFrm_loginname")).sendKeys("wick007");
	    driver.findElement(By.id("AccountFrm_password")).sendKeys("jw007");
	    driver.findElement(By.id("AccountFrm_confirm")).sendKeys("jw007");
	    driver.findElement(By.id("AccountFrm_newsletter1")).click();
	    driver.findElement(By.id("AccountFrm_agree")).click();

		

	}
}
