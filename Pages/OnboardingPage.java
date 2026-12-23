package Pages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class OnboardingPage {

	
	private WebDriver driver;
	private Elementutils utils;
	
	//constructor
	public OnboardingPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//page locators
	private By pageHeading=By.xpath("//h2[text()='Set up your organization']");
	private By setupProgress=By.xpath("//span[text()='Setup progress']/following-sibling::span[1]");
	
	
	//Organizaion step locators
	private By orgNameField=By.xpath("//input[@name='orgName']");
	private By branchNameField=By.xpath("//input[@name='branchName']");
	private By hubCodeField   = By.xpath("//input[@name='hubCode']");
	private By depotAddressField = By.xpath("//input[@name='line1']");
	private By cityField         = By.xpath("//input[@name='city']");
	private By stateField        = By.xpath("//input[@name='state']");
	private By postalCodeField   = By.xpath("//input[@name='postalCode']");
	private By timezoneDropDown  = By.xpath("//select[@name='timezone']");
    private By operatingHours    = By.xpath("//input[@name='operatingHours']");
	private By continueButton    = By.xpath("//button[text()='Continue']");
	
	
	
	//page checks
	public boolean isOnboardingPageDisplayed() {
		try {
			utils.waitForUrlContains("/auth/onboarding");
			return utils.isDisplayed(pageHeading);
		}catch (Exception e) {
			return false;
		}
	}
	
	public boolean isTextDisplayed(String text) {
		return utils.isTextDisplayed(text);

	}
	
	public String getSetupProgress() {
		return utils.getText(setupProgress).trim();
	}
	
	public boolean isSetupProgress(String expected) {
		try {
			return utils.waitForText(setupProgress, expected);		
		}catch(Exception e) {
			return false;
		}
	}
	
	public void fillOrganizationDetails(Map<String, String> data){
		utils.type(orgNameField, data.get("Organization name"));
		utils.type(branchNameField, data.get("Primary branch name"));
		utils.type(hubCodeField, data.get("Hub Code"));
		utils.type(depotAddressField, data.get("Depot Address"));
		utils.type(cityField, data.get("City"));
		utils.type(stateField, data.get("State"));
		utils.type(postalCodeField, data.get("Postal Code"));
		utils.selectByValue(timezoneDropDown,data.get("Operating timezone"));
		utils.type(operatingHours, data.get("Operating hours"));
	}
	
	public void clickContinue() {
		utils.click(continueButton);
	}
	
	

}
