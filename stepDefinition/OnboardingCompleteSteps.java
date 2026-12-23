package stepDefinition;

import DriverFactory.DriverFactory;
import Pages.DashboardPage;
import Pages.OnboardingCompletePage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;

public class OnboardingCompleteSteps {
	
	private OnboardingCompletePage completePage() {
		return new OnboardingCompletePage(DriverFactory.getDriver());
	}
	
	private DashboardPage dashboardPage() {
		return new DashboardPage(DriverFactory.getDriver());
	}
	
	@Then("Organization Onboarding Complete page should be displayed")
	public void organization_onboarding_complete_page_should_be_displayed() {
		Assert.assertTrue(completePage().isOnboardingCompleteDisplayed(),
				"Organization Onboarding Complete page is not displayed");

	}
	@When("user clicks on Enter Operations Dashboard button")
	public void user_clicks_on_enter_operations_dashboard_button() {
		completePage().clickEnterOperationsDashboard();

	}
	
	@And("Operations dashboard should be launched")
	private void operations_dashboard_should_should_be_launched() {
		Assert.assertTrue(dashboardPage().isDashboardDisplayed(),
				"Operations Dashboard is not launched ");

	}

}
