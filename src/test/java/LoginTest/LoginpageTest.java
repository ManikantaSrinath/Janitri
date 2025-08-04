package LoginTest;

import org.testng.Assert;
import org.testng.annotations.Test;

import Login.Loginpage;

public class LoginpageTest extends BestTest{
	
	
	
	@Test(priority = 1)
	public void Ptest1() {
		Loginpage lp = new Loginpage(Driver);
		lp.Setloginbtn();		
	}
	
	@Test(priority = 2)
	public void Ptest2() throws InterruptedException {
		Loginpage lp = new Loginpage(Driver);
		Thread.sleep(10000);
		lp.Setloginid("Srinath");
		lp.Setpass("Srinath@111");
		lp.Setloginbtn();
		String sp = lp.SetCnftxt();
		Assert.assertEquals(sp, "Invalid Credentials");
		System.out.println(sp);
	}
	
	@Test(priority = 3)
	public void Ptest3() throws InterruptedException {
		Loginpage lp = new Loginpage(Driver);
		Thread.sleep(10000);
		lp.Setpass("Srinath@1233445");
		Thread.sleep(2000);
		Assert.assertTrue(lp.isPasswordMasked(), "Password should be masked");
		lp.togglePasswordVisibility();
		
	}
	
	@Test(priority = 4)
	public void Ptest4() {
		Loginpage lp = new Loginpage(Driver);
		String tittle = lp.settittlt();
		Assert.assertEquals(tittle,"Janitri");
		System.out.println(tittle);		
		String subttl = lp.Setsubttl();
		Assert.assertEquals(subttl, "Your Pregnancy and Newborn Monitoring Partner");
		System.out.println(subttl);
		Assert.assertTrue(lp.isUsernameVisible(), "Username field is not visible");
	    Assert.assertTrue(lp.isPasswordVisible(), "Password field is not visible");
	}

}
