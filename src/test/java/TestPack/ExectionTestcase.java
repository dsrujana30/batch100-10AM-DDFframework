package TestPack;

import java.awt.AWTException;
import java.io.IOException;

import org.testng.annotations.Test;
import BasePack.BaseClass;

public class ExectionTestcase extends BaseClass {

	@Test 
	public void Mytestcase() throws InterruptedException, AWTException, IOException {
		
		Scripting s = new Scripting ();
		s.Login();
	//	s.addempl();
	//	s.oneexcelemp();
		s.multexcelemp();
		//s.editone();
	//	s.multedit();
	}
  
}

