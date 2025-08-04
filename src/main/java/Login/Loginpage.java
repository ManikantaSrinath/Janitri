package Login;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Loginpage {
	
	public WebDriver Driver;
	public Loginpage(WebDriver Driver) {
		this.Driver = Driver;
		PageFactory.initElements(Driver, this);
	}
	
	

	
	@FindBy(xpath="//input[@id='formEmail']")
	WebElement  Loginid;
	
	@FindBy(xpath = "//input[@id='formPassword']")
	WebElement pass;
	
	@FindBy(xpath = "//button[normalize-space()='Log In']")   //button[normalize-space()='Log In']
	WebElement Loginbtn;
	
	@FindBy(xpath = "//div[@class='form-content']//div[2]//img")
	WebElement eyeicon;
	
	@FindBy(xpath = "//p[@class='normal-text']")
	WebElement cnftxt;
	
	@FindBy(xpath = "//p[@class='sub-title']")
	WebElement subTittlt;
	
	
	public void Setloginid(String id) {
		Loginid.sendKeys(id);
	}
	
	public void Setpass(String pwd) {
		pass.sendKeys(pwd);
	}
	
	public void Setloginbtn() {
		Loginbtn.click();
	}

	public String SetCnftxt() {
		return cnftxt.getText();
	}
	
	public boolean isLoginButtonEnabled() {
		return Loginbtn.isEnabled();
	    }

	public boolean isPasswordMasked() {
		return pass.getAttribute("type").equals("password");
	    }

	public void togglePasswordVisibility() {
		eyeicon.click();
	    }
	
	public String settittlt() {
		return Driver.getTitle();
	}
	
	public String Setsubttl() {
		return subTittlt.getText();
	}
	
	public boolean isUsernameVisible() {
        return Loginid.isDisplayed();
    }

    public boolean isPasswordVisible() {
        return pass.isDisplayed();
    }

	
	
	
}
