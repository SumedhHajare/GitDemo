package stepDefinition;

import java.util.List;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class MainSteps {
	@Given("setup the entries in database")
	public void setup_the_the_entries_in_database() {
//		System.out.println("#############################");
		System.out.println("setup the entries in database");
	}

	@And("launch the browser from config variable")
	public void launch_the_browser_from_config_variable() {
		System.out.println("launch the browser from config variable");
	}

	@And("hit the home page url of banking site")
	public void hit_the_home_page_url_of_banking_site() {
		System.out.println("hit the home page url of banking site");
	}
	@Given("User is on NetBanking landing page")
	public void user_is_on_net_banking_landing_page() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("User landed on netbanking page");
	}

	@Given("User is on Practice landing page")
	public void user_is_on_practice_landing_page() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("User landed on Practice page");
	}

//	@When("User logininto application with {string} and password {string}")
//	public void user_logininto_application_with_and_password(String username, String password) {
//		// Write code here that turns the phrase above into concrete actions
//		System.out.println("User logininto application with " + username + " and password " + password);
//	}
	@When("^User logininto application with (.+) and password (.+)$")
	public void user_logininto_application_with_and_password(String username, String password) {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("User logininto application with " + username + " and password " + password);
	}

	@When("User Signup into application")
	public void user_signup_into_application(List<String> data) {
//		driver.FindElement(By.Xpath("xpath").Sendkeys(data.get(0));
		System.out.println(data.get(0));
		System.out.println(data.get(1));
		System.out.println(data.get(2));
		System.out.println(data.get(3));
	}

	@Then("Home page is displayed")
	public void home_page_is_displayed() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("Home page is displayed");
	}

	@Then("Cards are displayed")
	public void cards_are_displayed() {
		// Write code here that turns the phrase above into concrete actions
		System.out.println("Cards are displayed");
	}
}
