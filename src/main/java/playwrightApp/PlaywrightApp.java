package playwrightApp;

import org.jboss.aerogear.security.otp.Totp;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.AriaRole;

public class PlaywrightApp {
	
	public static void main (String[] args) {
		//Setup
		Playwright playwright = Playwright.create();
	      Browser browser = playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
	      BrowserContext context = browser.newContext();
	      Page page = context.newPage();
	      page.navigate("https://account.microsoft.com/account");
   	      page.getByText("Sign in to manage your").click();
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Sign in to your Microsoft")).first().click();
   	      page.getByText("Sign in No account? Create one! Can’t access your account? Back Next Sign-in").click();
   	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).click();
   	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).click();
   	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Enter your email, phone, or")).fill("automationfordeeps@hotmail.com");
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Next")).click();
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Use your password")).click();
   	      page.getByRole(AriaRole.TEXTBOX, new Page.GetByRoleOptions().setName("Password")).fill("Canada@2026");
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Show password")).click();
   	      page.getByTestId("primaryButton").click();
   	      Totp totp = new Totp("mrts4pborrdqs2iu");
   	      String code = totp.now();	     
   	      page.getByTestId("otc-confirmation-input").fill(code);
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Verify")).click();
   	      page.getByTestId("secondaryButton").click();
   	      page.navigate("https://account.microsoft.com/account-checkup?uaid=de3dd3740664ad7de9236ef0aa6ce1ca&cv=ocFiszic3UmY7NYz.13.82&client_id=4831683A&client_flight=cmmenbvo5zj&launchMethod=autoLaunch&mkt=en-US&origin=AMC_Home&ru=https%3A%2F%2Faccount.microsoft.com%2F%3Frefd%3Daccount.microsoft.com");
   	      page.getByRole(AriaRole.BUTTON, new Page.GetByRoleOptions().setName("Close")).click();	
		
	}
	
}