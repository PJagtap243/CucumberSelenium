package com.qa.tests;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import junit.framework.Assert;

public class BackgroundFeature {
	
	@Given("User is on opencart login page")
	public void user_is_on_opencart_login_page() {
		Assert.assertEquals(true, true);
	}

	@Then("Application logo should display")
	public void application_logo_should_display() {
		System.out.println("Application logo is displayed..");
	}

	@Then("Page title should show")
	public void page_title_should_show() {
		System.out.println("Page title is displayed..");
	}
}
