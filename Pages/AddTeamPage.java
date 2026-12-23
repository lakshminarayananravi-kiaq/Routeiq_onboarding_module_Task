package Pages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import utilities.Elementutils;


public class AddTeamPage {
	
	private WebDriver driver;
	private Elementutils utils;
	
	//constructor
	public AddTeamPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);
	}
	
	//Locators
	private By addMemberLink=By.xpath("//button[text()='Add another team member or driver']");
	private By firstRowName=By.xpath("(//tbody/tr)[1]/td[1]");
	
	private By formTitle =By.xpath("//h3[text()='Add Team Member']");
	private By fullNameField= By.xpath("//input[@placeholder='Vikram Sharma']");
	private By workEmailField=By.xpath("//input[@placeholder='vikram.s@shreefreight.in']");
	private By mobileField= By.xpath("//input[@type='tel']");
	private By roleDropDown= By.xpath("//label[contains(text(),'Operational role selection')]/following-sibling::select");
	private By saveMemberButton= By.xpath("//button[text()='Save & Add Member']");
	
	
	public void clickAddAnotherMember() {
		WebElement link=utils.waitForPresence(addMemberLink);
		new Actions(driver).scrollToElement(link).perform();
		utils.click(addMemberLink);
	}
	
	public void fillMemberDetails(Map<String, String> data) {
		utils.type(fullNameField, data.get("Full Name"));
		utils.type(workEmailField, data.get("Work Email"));
		
		utils.type(mobileField, "+91" + data.get("Mobile Number"));
		utils.selectByVisibleText(roleDropDown, data.get("Operational Role"));
	}
	
	
	public void clickSaveMember() {
		utils.click(saveMemberButton);
		
	}
	
	//validations
	public boolean isFormDisplayed() {
		return utils.isDisplayed(formTitle);
	}
	
	public boolean isFormClosed() {
		try {
			return utils.waitForInvisibility(formTitle);
		}catch(Exception e) {
			return false;
			
		}
	}
	
	public boolean isNameInFirstRow(String name) {
		try {
			return utils.waitForText(firstRowName, name);
			
		}catch( Exception e) {
			return false;
			
		}
	}
	
	public boolean isMemberInList(String name) {
		By memberName=By.xpath("//input[@aria-label='Full name' and @value='" + name + "']");
		try {
			return utils.waitForVisible(memberName).isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
		
		public String getFirstRowText() {
			return utils.getText(firstRowName);
		}
		
		public boolean isTextDisplayed(String text) {
			return utils.isTextDisplayed(text);
		}
	}
	
