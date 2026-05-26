package BasePack;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;

public class BaseClass {
	
	public static WebDriver driver ;
	public static Properties obj ;
	 @BeforeClass
	  public void OpenBrower() throws IOException {
		 System.setProperty("webdriver.chrome.driver", "C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\MyBrower\\chromedriver.exe");
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();	
		 
		 FileInputStream file = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\InputData");
		 
		  obj = new Properties();
		 obj.load(file); //Flat file data loaded to properties 
		 
//		  String k = obj.getProperty("R");
//		  System.out.println(k); 
	  }
	 
	 

  @AfterMethod
  public void CloseBrower() {
	 // driver.quit();
	  System.out.println("Test case are executed sucessfully");
  }

 

}
