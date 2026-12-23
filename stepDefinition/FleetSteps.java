package stepDefinition;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

import DriverFactory.DriverFactory;
import Pages.FleetPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.FakerUtils;

public class FleetSteps {
	
	private String regNo;
	
	//Get fleet page using the current browser
	private FleetPage fleetPage() {
		return new FleetPage(DriverFactory.getDriver());
	}
	
	//public void fleet_page_should_be_displayed() {
	//	Assert.assertTrue(fleetPage().isFleetPageDisplayed());
	//}
	
	@When("user clicks on Add vehicle button")
	public void user_clicks_on_add_vehicle_button() {
		fleetPage().clickAddVehicle();
		
	}
	
	@Then("Add Starter Vehicle form should be displayed")
	public void add_starter_vehicle_form_should_be_displayed() {
		Assert.assertTrue(fleetPage().isAddVehicleFormDisplayed(),
				"Add Starter Vehicle form is not displayed");
	}
	
	@And("user fills vehicle details")
	public void user_fills_vehicle_details(DataTable dataTable) {
		Map<String, String> data= new HashMap<>(dataTable.asMap());
		
		if("FAKER_REGNO".equals(data.get("Registration Plate"))) {
			data.put("Registration Plate", FakerUtils.getVehicleRegNo());
		}
		
		regNo=data.get("Registration Plate");
		fleetPage().fillVehicleDetails(data);	
	}
	
	@And("user clicks on Save Vehicle button")
	public void user_clicks_on_save_vehicle_button() {
		fleetPage().clickSaveVehicle();	
	}
	
	@And("new vehicle registration number should be displayed in the first row of the list")
	public void new_vehicle_registration_number_should_be_displayed_in_the_first_row_of_the__list() {
		          Assert.assertTrue(fleetPage().isPlateInFirstRow(regNo), 
		        		  "Expected plate " + regNo + " in first row, but found: " + fleetPage().getFirstRowPlate());
		          
	}	
	
	@When("user clicks on Continue button in fleet step")
	public void user_clicks_on_continue_button_in_fleet_step() {
		fleetPage().clickContinueToUsersAndRoles();

	}
	
	@Then("vehicle form should show error {string}")
	public void vehicle_form_should_show_error(String expected) {
		String browserMsg=fleetPage().getBrowserMessage();
		boolean shown=expected.equals(browserMsg) || fleetPage().isTextDisplayed(expected);
		Assert.assertTrue(shown , "Error not shown: " +expected + " | Browser message: " + browserMsg);
	}
	
	

}
