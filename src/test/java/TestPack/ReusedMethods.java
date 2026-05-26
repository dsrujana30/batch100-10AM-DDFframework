package TestPack;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;

public class ReusedMethods extends ExectionTestcase {
	
	public WebElement XP (String k) {
		 
	return driver.findElement(By.xpath(obj.getProperty(k)));
	}
	
	public void t (int r) throws InterruptedException {
		
		int h = 1000 *r ;
		Thread.sleep(h);
	}
	
	public void ss (String e) throws IOException {
		File s = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		File T = new File("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\testEvidences\\" + e + ".jpg");
		FileHandler.copy(s, T);
	}
}
