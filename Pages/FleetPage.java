package Pages;

import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import utilities.Elementutils;

public class FleetPage {
	
	private WebDriver driver;
	private Elementutils utils;
	
	//constructors
	public FleetPage(WebDriver driver) {
		this.driver=driver;
		this.utils=new Elementutils(driver);	
	}
	
	//Locators
	private By pageHeading = By.xpath("//h2[text()='Configure your fleet & vehicles']");
	private By addVehicleButton = By.xpath("//button[text()='Add vehicle']");
	private By firstRowPlate = By.xpath("(//tbody/tr)[1]/td[1]//span");
	private By continueToUsersButton= By.xpath("//button[text()='Continue to Users & Roles']");
	
	private By addVehicleFormTitle= By.xpath("//h3[text()='Add Starter Vehicle']");
	private By regPlateField = By.xpath("//input[@placeholder='e.g. TN-01-AB-1234']");
	private By fuelTypeDropdown= By.xpath("//label[contains(text(), 'Fuel type')]/following-sibling::select");
	private By bodyTypeDropDown=By.xpath("//label[contains(text(),'Body Type')]/following-sibling::select");
	private By modelField      = By.xpath("//input[@placeholder='e.g. Tata Ace / Eicher Pro']");
	private By payloadField    = By.xpath("//input[@placeholder='e.g. 2.5']");
	private By telematicsDropdown = By.xpath("//label[contains(text(),'Telematics Feed')]/following-sibling::select");
	private By saveVehicleButton = By.xpath("//button[text()='Save Vehicle']");
	
	//page checks
	public boolean isFleetPageDisplayed() {
		try {
			utils.waitForUrlContains("/onboarding/fleet");
			return utils.isDisplayed(pageHeading);
		}catch (Exception e) {
			return false;
		}
	}
	
	public void clickAddVehicle() {
		utils.click(addVehicleButton);
	}
	
	public void fillVehicleDetails(Map<String, String> data) {
		utils.type(regPlateField, data.get("Registration Plate"));
		utils.selectByVisibleText(fuelTypeDropdown, data.get("Fuel type"));
		utils.type(modelField, data.get("Model"));
		utils.type(payloadField, data.get("Payload Capacity"));
		utils.selectByVisibleText(bodyTypeDropDown, data.get("Body Type"));
		utils.selectByVisibleText(telematicsDropdown, data.get("Telematics Feed"));
		
	}
	
	public void clickSaveVehicle() {
		utils.click(saveVehicleButton);
	}
	
	public void clickContinueToUsersAndRoles() {
		utils.click(continueToUsersButton);
	}
	
	public boolean isAddVehicleFormDisplayed() {
		return utils.isDisplayed(addVehicleFormTitle);
	}
	public String getFirstRowPlate() {
		return utils.getText(firstRowPlate);
	}
	
	public boolean isPlateInFirstRow(String regNo) {
		try {
			return utils.waitForText(firstRowPlate, regNo);
		}catch (Exception e) {
			return false;
		}
	}
	
	public String getBrowserMessage() {
		By[] fields= { regPlateField, modelField, payloadField};
		for (By field : fields) {
			String msg=utils.waitForPresence(field).getDomProperty("validationMessage");
			if (msg!=null && !msg.isEmpty()) {
				return msg;
			}
		}
		return "";
		
	}
	
	public boolean isTextDisplayed(String text) {
		return utils.isTextDisplayed(text);

	}
	

	

}
