Feature: Check the background feature

Background:
	Given User is on opencart login page

@Smoke
Scenario: Check application logo is displayed
	Then Application logo should display

@Regression @Smoke
Scenario: Check the title of the page
	Then Page title should show