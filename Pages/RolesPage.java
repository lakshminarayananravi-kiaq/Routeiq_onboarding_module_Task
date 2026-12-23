package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class RolesPage {
	private WebDriver driver;
	private Elementutils utils;
	
	
	
	public RolesPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
		
	}
	
	//locators
	private By continueToRolesButton=By.xpath("//button[text()='Continue to roles']");
	private By exportCSVButton = By.xpath("//button[text()='Export Matrix CSV']");
	private By confirmFinishButton=By.xpath("//button[text()='Confirm Roles & Finish Setup']");
	
	
	
	public void clickContinueToRoles() {
		utils.click(continueToRolesButton);

	}
	
	public OnboardingCompletePage clickConfirmAndFinish() {
		utils.click(confirmFinishButton);
		return new OnboardingCompletePage(driver);
				
	}
	
	public boolean isRolesPageDisplayed() {
		try {
			utils.waitForUrlContains("/onboarding/rbac");
			return true;
			
		}catch(Exception e) {
			return false;
		}
		
		

	}
	
	
	public boolean isExportCSVClickable() {
		try {
			return utils.waitForClickable(exportCSVButton).isEnabled();
			
		}catch (Exception e) {
			return false;
		}

	}
	
	
	public boolean isColumnHeeadingDisplayed(String heading) {
		return utils.isTextDisplayed(heading);

	}
	
	
	

}
