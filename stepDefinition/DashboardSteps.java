package stepDefinition;

import DriverFactory.DriverFactory;
import Pages.DashboardPage;
import Pages.HubSelectionPage;
import Pages.Loginpage;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

import org.testng.Assert;
import utilities.ConfigReader;


public class DashboardSteps {
	
	//Get DashBoard page using the current browser
	private DashboardPage dashboardPage() {
		return new DashboardPage(DriverFactory.getDriver()); 
	}

	//Login->hubselection->dashboard
	@Given("user is logged in and on the Operations dashboard")
	public void user_is_logged_in_and_on_the_operations_dashboard() {
		Loginpage loginPage=new Loginpage(DriverFactory.getDriver());
		loginPage.login(ConfigReader.get("APP_ORGANIZATION_CODE"),
				        ConfigReader.get("APP_WORK_EMAIL"),
				        ConfigReader.get("APP_PASSWORD"));
		
		HubSelectionPage hubPage=new HubSelectionPage(DriverFactory.getDriver());
		hubPage.selectHub(ConfigReader.get("hubName"));
		hubPage.clickLaunchDashboard();
		
		Assert.assertTrue(dashboardPage().isDashboardDisplayed(), "Dashboard not displayed");
		
	}
	
	@Then("operations dashboard page should be displayed")
	public void operations_dashboard_page_should_be_displayed() {
		Assert.assertTrue(dashboardPage().isDashboardDisplayed(), "Operation dashboard is not displayed");
		Assert.assertTrue(dashboardPage().getCurrentUrl().contains("/app/dashboard"),
				                 "URL is not /app/dashboard.Actual: " + dashboardPage().getCurrentUrl());
	}

	
	@And("selected hub {string} should be shown on the dashboard")
	public void selected_hub_should_be_shown_on_the_dashboard(String hubName) {
		Assert.assertTrue(dashboardPage().isSelectedHubDisplayed(hubName),
				          "Selected hub not shown on dashboard: " + hubName);
		
	}
	
	
	
	@When("user clicks on Onboarding from the sidebar menu")
	public void user_clicks_on_onboarding_from_the_sidebar_menu() {
		dashboardPage().clickOnboardingMenu();

	}
	
	

}
