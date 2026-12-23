package stepDefinition;

import DriverFactory.DriverFactory;
import Pages.AddTeamPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utilities.FakerUtils;

import java.util.HashMap;
import java.util.Map;

import org.testng.Assert;

public class AddTeamSteps {
	
	private String memberName;
	
	private AddTeamPage addteamPage() {
		return new AddTeamPage(DriverFactory.getDriver());
		
	}
	
	@When("user clicks on Add another team member or driver")
	public void user_clicks_on_add_another_team_member_on_driver() {
		addteamPage().clickAddAnotherMember();
	}
	
	@Then("Add Team Member form should be displayed")
	public void add_team_member_form_should_be_displayed() {
		Assert.assertTrue(addteamPage().isFormDisplayed(),"Add Team Member form is not displayed");
	
	}
	
	@When("user fills team member details")
	public void user_fills_team_member_details(DataTable dataTable) {
		Map<String, String> data=new HashMap<>(dataTable.asMap());
		
		if("FAKER_NAME".equals(data.get("Full Name"))) {
			data.put("Full Name",  FakerUtils.getFirstName()+ " " + FakerUtils.getLastName());
		}
		
		if("FAKER_EMAIL".equals(data.get("Work Email"))) {
			data.put("Work Email",  FakerUtils.getEmail());
		}
		
		if("FAKER_MOBILE".equals(data.get("Mobile NUMBER"))) {
			data.put("Mobile Number",  FakerUtils.getPhoneNumber());
		}
		
		memberName=data.get("Full Name");
		addteamPage().fillMemberDetails(data);
			
		}
	
	@And("user clicks on Save & Add Member button")
	public void user_clicks_on_save_add_member_button() {
		addteamPage().clickSaveMember();
	}
	
	@Then("Add Team Member form should be closed")
	public void add_team_member_form_should_be_closed() {
		Assert.assertTrue(addteamPage().isFormClosed(),"Add Team member form is still open");
	}
	
	@And("new team member name should be displayed in the first row of the list")
	public void new_team_member_name_should_be_displayed_in_the_first_row_of_the_list() {
		Assert.assertTrue(addteamPage().isMemberInList(memberName), 
				"Expected " +  memberName + "not found in the team list");

	}
	
	@Then("member form should show error {string}")
	public void member_form_should_be_show_error(String expected) {
		Assert.assertTrue(addteamPage().isTextDisplayed(expected),
				"Error not shown on form: " + expected );

	}
	}
		

	

