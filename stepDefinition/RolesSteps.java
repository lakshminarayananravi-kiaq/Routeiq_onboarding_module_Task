package stepDefinition;

import java.util.ArrayList;
import java.util.List;

import DriverFactory.DriverFactory;
import Pages.RolesPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.When;

import org.testng.Assert;

public class RolesSteps {
	
	private RolesPage rolesPage() {
		return new RolesPage(DriverFactory.getDriver());
		
	}
	
	@When("user clicks on Continue to roles button")
	public void user_clicks_on_continue_to_roles_butt0n() {
	  rolesPage().clickContinueToRoles();

	}
	
	@And("Roles & Permission page should be displayed")
	public void roles_permission_page_should_be_displayed() {
		Assert.assertTrue(rolesPage().isRolesPageDisplayed(),"Roles & Permission page is not displayed");

	}
	@And("Export Matrix CSV button should be clickable")

	private void export_matrix_csv_button_should_be_clickable() {
		Assert.assertTrue(rolesPage().isExportCSVClickable(), "Export CSV button is not clickable");
		

	}
		
	
	
	@And("role matrix should displayed the column headings")
	public void role_matrix_should_display_the_column_headings (DataTable dataTable){
		List<String> headings = dataTable.asList();
		List<String> missing =new ArrayList<>();
		
		for(String heading : headings) {
			if(!rolesPage().isColumnHeeadingDisplayed(heading)) {
				missing.add(heading);
			}
		}
		Assert.assertTrue(missing.isEmpty(), "Missing column headings: " + missing);
		
	}
	
	@When("user clicks on Confirm Roles & Finish Setup button")
	public void user_clicks_on_confirm_roles_finish_setup_button() {
		rolesPage().clickConfirmAndFinish();
	}


}
