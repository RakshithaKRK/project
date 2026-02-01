package testcases;

import org.testng.annotations.Test;

import baseclasses.Baseclassfile;
import pomclasses.LoginPom;

public class LoginTest extends Baseclassfile{


	@Test(priority=0)
	public void TCC01_LoginTest() {
		LoginPom LP = new LoginPom(driver);
		LP.EnterUsername("practice");
		LP.EnterPassword("SuperSecretPassword!");
		LP.ClickLogin();
	}
	@Test(priority=1)
	public void TCC02_LoginTest() {
		LoginPom LP = new LoginPom(driver);
		LP.EnterUsername("practice");
		LP.EnterPassword("SuperSecretPassword");
		LP.ClickLogin();
	}
}
