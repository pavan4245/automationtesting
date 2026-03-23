Feature: LoginPage Validation

Scenario Outline: Login validation
Given I navigated to LoginPage
When  I log in using <userid> and <pword>
Then productcatalaogue page should be displayed
Examples:
|    userid         |       pword    |
|pavan4245@gmail.com|   Pavan@123    |