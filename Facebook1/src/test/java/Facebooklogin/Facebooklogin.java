package Facebooklogin;



import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.auto.Facebook.FacebookPOM;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import excelreader.ExcelReader;
import urls.urls;

public class Facebooklogin {
	private Playwright playwright;
	private Browser browser;
	private Page page;
	private FacebookPOM fbPage;

	private String username;
	private String password;

	
	
	
	
	@BeforeMethod
	public void setup() {
	    String env = "prod";
	    String excelPath = "C:\\Users\\kavya.y\\eclipse-workspace\\Facebook1\\Excel\\Facebookdata.xlsx";

	    String baseUrl = urls.getUrl(env);
	    String[] credentials = ExcelReader.getCredentials(env, excelPath);

	    username = credentials[0];
	    password = credentials[1];

	    playwright = Playwright.create();
	    browser = playwright.chromium().launch(
	        new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
	    page = browser.newPage();
	    page.navigate(baseUrl);

	    // Assign fbPage at class level
	    fbPage = new FacebookPOM(page);
	}
	@Test
	public void testValidLogin() {
		{
	    fbPage.login(username, password);
	    
        fbPage.clickLogin();
	    
	    // Wait to ensure the page updates after login
     // Wait for login page to load
        page.waitForTimeout(8000);

        // Get page title and assert
        String actualTitle = page.title();
        System.out.println("Logged in Page Title: " + actualTitle);

       // Assert.assertFalse(fbPage.isErrorMessageDisplayed(), "Error message should not appear for valid login.");
        Assert.assertTrue(actualTitle.toLowerCase().contains("facebook"), "Title should contain 'Facebook'");
        
		}
}
@Test
	public void testInvalidPassword() {
		String[] creds = ExcelReader.getCredentials("prod", "C:\\Users\\kavya.y\\eclipse-workspace\\Facebook1\\Excel\\Facebookdata.xlsx");
		String username = creds[0];
		String invalidPassword = creds[2];

		fbPage.login(username, invalidPassword);
		fbPage.clickLogin();
		page.waitForTimeout(10000);
		String expectedErrorMessage = fbPage.getErrorMessage();
		String actualErrorMessage = fbPage.getErrorMessage();
		
		Assert.assertEquals(actualErrorMessage, expectedErrorMessage);
	    System.out.println("Error Message: " + actualErrorMessage);
       
	}
	
   @Test
public void testForgotPassword() {
		fbPage.clickForgotPassword();
		page.waitForTimeout(10000);
		System.out.println("Navigated to Forgot Password.");
	}

   @Test
public void testLoginPageUI() {
		if (fbPage.isLoginPageLoaded()) {
			System.out.println("Login page loaded correctly.");
		} else {
			System.out.println("Login page elements missing.");
		}
	}
    
  @AfterMethod
  
	public void tearDown() {
		page.close();
		playwright.close();
	}

}
