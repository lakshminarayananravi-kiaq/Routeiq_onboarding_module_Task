package stepDefinition;

import java.util.Map;

import org.testng.Assert;

import DriverFactory.DriverFactory;
import Pages.OnboardingPage;
import io.cucumber.datatable.DataTable;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class OnboardingSteps {
	
	//Get Onboarding page using the current browser
	
	private OnboardingPage onboardingPage() {
		return new OnboardingPage(DriverFactory.getDriver());
	}
	
	// page checks
	
	@Then("onboarding page should be displayed")
	public void onboarding_page_should_be_displayed() {
		Assert.assertTrue(onboardingPage().isOnboardingPageDisplayed(), "Onboarding page not displayed");;

	}
	
	@And("{string} heading should be shown")
	public void heading_should_be_shown(String heading) {
		Assert.assertTrue(onboardingPage().isTextDisplayed(heading),"Heading not shown: " +heading);
	}
	
	
	@And("setup progress should show {string}")
	public void setup_progress_should_show(String expected) {
		Assert.assertTrue(onboardingPage().isSetupProgress(expected),
		                  "Setup progress expected " + expected + " but found " + onboardingPage().getSetupProgress());
		
	}
	
	
	@When("user fills organization details")
	public void user_fills_organization_details(DataTable dataTable) {
		Map<String, String> data=dataTable.asMap();
		onboardingPage().fillOrganizationDetails(data);
			
	}
	
	
	@And("user clicks on Continue button")
	public void user_clicks_on_continue_button() {
		onboardingPage().clickContinue();
		

	}
	
	@Then("{string} validation message should be shown")
	public void validation_message_should_be_shown(String expected) {
		Assert.assertTrue(onboardingPage().isTextDisplayed(expected), 
				         "Validation message not shown: " + expected);
		

	}
	
	
		

	}
	
	

