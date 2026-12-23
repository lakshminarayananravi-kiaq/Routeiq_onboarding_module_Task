package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class OnboardingCompletePage {
	
	private WebDriver driver;
	private Elementutils utils;
	
	//constructor
	public OnboardingCompletePage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
		
	}
	
	//locators
	private By completeHeading= By.xpath("//h1[text()='Organization Onboarding Complete']");
	private By enterDashboardButton=By.xpath("//button[text()='Enter Operations Dashboard']");
	
	public DashboardPage clickEnterOperationsDashboard() {
		utils.click(enterDashboardButton);
		return new DashboardPage(driver);
	}
		
		//validations
		public boolean isOnboardingCompleteDisplayed(){
			return utils.isDisplayed(completeHeading);
			
		}

	

}
