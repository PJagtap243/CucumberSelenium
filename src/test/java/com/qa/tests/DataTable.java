package com.qa.tests;

import java.util.List;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class DataTable {
	
	@Given("User is on login page")
	public void user_is_on_login_page() {
	    System.out.println("User is on login page...");
	}

	@When("User enters the login credentials")
	public void user_enters_the_login_credentials(io.cucumber.datatable.DataTable dataTable) {
		
		System.out.println("Entering the credentials..");
	   List<List<String>> credList =  dataTable.asLists(String.class);
	   for(List<String> i : credList) {
		   System.out.println(i);
	   }
	}

	@Then("User should be logged into the application")
	public void user_should_be_logged_into_the_application() {
	    System.out.println("User logged into the application..");
	}

}
