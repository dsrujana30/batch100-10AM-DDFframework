package TestPack;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class Scripting extends ReusedMethods {

	public void Login() throws IOException {
		  driver.get(obj.getProperty("URL"));
		  XP("XUN").sendKeys(obj.getProperty("UN"));
		 XP("XPWD").sendKeys(obj.getProperty("PWD"));
		  XP("XSUB").click();
		  
		  ss ("Afterlogin"); // screenshot
	  }
	//add employee
	
	public void addempl() throws InterruptedException, AWTException{
		
		t(2);
		
		Actions A = new Actions(driver);
		A.moveToElement(XP("XPIM")).perform();
		t(1);
		
		XP("XADDEmp").click();
		
		t(1);
		
		driver.switchTo().frame(XP("Xiframe"));
		
		t(1);
		
		XP("XID").clear();
		
		XP("XID").sendKeys("123");
		XP("XLAST").sendKeys("LASTN");
		XP("XMID").sendKeys("XMID");
		XP("XFIRST").sendKeys("FIRST");
		XP("XNICK").sendKeys("NICK");
		t(1);
		
		A.moveToElement(XP("XPOHOT")).click().perform();
		t(1);
		
		StringSelection ss = new StringSelection("C:\\Users\\ADMIN\\Desktop\\RobotPic.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		t(1);
		
		Robot R  = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		t(1);
		
		R.keyPress(KeyEvent.VK_ENTER);
	     R.keyRelease(KeyEvent.VK_ENTER);
	     
	     XP("XSAVE").click();
		
	     t(2);
	     
	     XP("XBACK").click();			
	}
	public void oneexcelemp() throws IOException, AWTException, InterruptedException {
		 FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\empmult.xlsx");
		 XSSFWorkbook w = new XSSFWorkbook(fis);
		 XSSFSheet sht = w.getSheet("empmult");
		//String eid = sht.getRow(1).getCell(0).getStringCellValue();
		 int eid = (int) sht.getRow(1).getCell(0).getNumericCellValue();
		String efirst =  sht.getRow(1).getCell(1).getStringCellValue();
		String elast  = sht.getRow(1).getCell(2).getStringCellValue();
		String emid = sht.getRow(1).getCell(3).getStringCellValue();
		String enick = sht.getRow(1).getCell(4).getStringCellValue();
		
	t(2);
		
		Actions A = new Actions(driver);
		A.moveToElement(XP("XPIM")).perform();
		t(1);
		
		XP("XADDEmp").click();
		
		t(1);
		
		driver.switchTo().frame(XP("Xiframe"));
		
		t(1);
		
		XP("XID").clear();
		
		XP("XID").sendKeys(String.valueOf(eid));
		XP("XLAST").sendKeys(elast);
		XP("XMID").sendKeys(emid);
		XP("XFIRST").sendKeys(efirst);
		XP("XNICK").sendKeys(enick);
		t(1);
		
		A.moveToElement(XP("XPOHOT")).click().perform();
		t(1);
		
		StringSelection ss = new StringSelection("C:\\Users\\ADMIN\\Desktop\\RobotPic.png");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		t(1);
		
		Robot R  = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		t(1);
		
		R.keyPress(KeyEvent.VK_ENTER);
	     R.keyRelease(KeyEvent.VK_ENTER);
	     
	 	t(1);
	 	ss(efirst+"_Before Save");
	     
	     XP("XSAVE").click();
		
	     t(2);
		 	ss(efirst+"_After Save");

	     XP("XBACK").click();		
	}
	public void multexcelemp() throws IOException, AWTException, InterruptedException {
		 FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\empmult.xlsx");
		 XSSFWorkbook w = new XSSFWorkbook(fis);
		 XSSFSheet sht = w.getSheet("empmult");
		 
		 for(int y = 1 ; y <= sht.getLastRowNum() ; y ++) {
		//String eid = sht.getRow(1).getCell(0).getStringCellValue();
		 int eid = (int) sht.getRow(y).getCell(0).getNumericCellValue();
		String efirst =  sht.getRow(y).getCell(1).getStringCellValue();
		String elast  = sht.getRow(y).getCell(2).getStringCellValue();
		String emid = sht.getRow(y).getCell(3).getStringCellValue();
		String enick = sht.getRow(y).getCell(4).getStringCellValue();
		
	t(2);
		
		Actions A = new Actions(driver);
		A.moveToElement(XP("XPIM")).perform();
		t(1);
		// just for testing
		
		XP("XADDEmp").click();
		
		t(1);
		
		driver.switchTo().frame(XP("Xiframe"));
		
		t(1);
		
		XP("XID").clear();
		
		XP("XID").sendKeys(String.valueOf(eid));
		XP("XLAST").sendKeys(elast);
		XP("XMID").sendKeys(emid);
		XP("XFIRST").sendKeys(efirst);
		XP("XNICK").sendKeys(enick);
		t(1);
		
		A.moveToElement(XP("XPOHOT")).click().perform();
		t(1);
		
		StringSelection ss = new StringSelection("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\ExcelPhoto\\" + efirst + ".jpeg");
		Toolkit.getDefaultToolkit().getSystemClipboard().setContents(ss, null);
		
		t(1);
		
		Robot R  = new Robot();
		R.keyPress(KeyEvent.VK_CONTROL);
		R.keyPress(KeyEvent.VK_V);
		R.keyRelease(KeyEvent.VK_CONTROL);
		R.keyRelease(KeyEvent.VK_V);
		
		t(1);
		
		R.keyPress(KeyEvent.VK_ENTER);
	     R.keyRelease(KeyEvent.VK_ENTER);
	 	t(1);
		 ss(efirst+"_Before Save");

	     XP("XSAVE").click();
		
	     t(2);
		 ss(efirst+"_After Save");

	     XP("XBACK").click();
	     
	     driver.switchTo().defaultContent();
	     
	     t(1);
	     ss(efirst+"_After Add");
	     System.out.println("-------Employee with name " + efirst + " added successfully");
	}
	}
	
	
	public void editone() throws IOException, InterruptedException {
		FileInputStream fis  = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\empmult.xlsx");
		XSSFWorkbook w = new XSSFWorkbook(fis);
		XSSFSheet sht = w.getSheet("edit");
		
		String elast =  sht.getRow(1).getCell(2).getStringCellValue();
		
		t(2);
		driver.switchTo().frame(XP("Xiframe"));	
		t(1);
		ss("Before Edit");
		driver.findElement(By.partialLinkText("Devi")).click();
		t(1);
		
		driver.findElement(By.xpath("//input[@value = 'Edit']")).click();
		
		XP("XLAST").clear();
		t(1);
		XP("XLAST").sendKeys(elast);
		
		driver.findElement(By.xpath("//input[@value = 'Save']")).click();
		t(1);
		
		driver.findElement(By.xpath("//input[@value = 'Back']")).click();
		}
		public void multedit () throws IOException, InterruptedException {
		
			FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\empmult.xlsx");
			XSSFWorkbook w = new XSSFWorkbook(fis);
			XSSFSheet sht = w.getSheet("edit");
			
			t(1);
			driver.switchTo().frame(XP("Xiframe"));	
			t(1);
			//driver.switchTo().frame("emplink");
			for (int y = 1 ; y<=sht.getLastRowNum() ; y++) {
				
				 String empName = sht.getRow(y).getCell(1).getStringCellValue();
				 driver.findElement(By.partialLinkText(empName)).click();
				 String newLastName = sht.getRow(y).getCell(2).getStringCellValue();
				 t(1);
				 driver.findElement(By.xpath("//input[@value = 'Edit']")).click();
					XP("XLAST").clear();
					t(1);
					XP("XLAST").sendKeys(newLastName);
					System.out.println("Sucessfull edited last name : " + newLastName);
					t(1);
					driver.findElement(By.xpath("//input[@value = 'Save']")).click();
					t(1);			
					driver.findElement(By.xpath("//input[@value = 'Back']")).click();
			}
		}
		public void deleteemp() throws IOException, InterruptedException {
			
			FileInputStream fis = new FileInputStream("C:\\Users\\ADMIN\\eclipse-workspace\\Batch10AM_OrangeHRM\\src\\data\\java\\DataPack\\empmult.xlsx");
			XSSFWorkbook w = new XSSFWorkbook(fis);
			XSSFSheet sht = w.getSheet("delete");
			t(1);
			driver.switchTo().frame(XP("Xiframe"));
			t(1);
			 String empName = sht.getRow(0).getCell(1).getStringCellValue();
			 driver.findElement(By.partialLinkText(empName));

			 
			
		}
}	
