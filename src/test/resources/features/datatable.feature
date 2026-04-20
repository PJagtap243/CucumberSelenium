Feature: Test the data table concet

Scenario: Check the data table flow

Given User is on login page
When User enters the login credentials
| prashant@gmail.com | Prashant@123 |
| pranjali@gmail.com | Pranjali@123 | 
Then User should be logged into the application