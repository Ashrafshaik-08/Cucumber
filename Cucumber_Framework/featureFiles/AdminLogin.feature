@tag
Feature: Admin Login Functionality
as a admin user i want check login with valid and invalid data
@ValidData
Scenario:
Admin login with valid data
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter user as "Admin"
And user enter pass as "Qedge123!@#"
And user click login button
Then user should login successfully
When user logout application
@MultipleData
Scenario Outline:
admin login with multipe data
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter user as "<username>"
And user enter pass as "<password>"
And user click login button
Then user should login successfully
When user logout application
Then click admin
Examples:
|username|password|
|Admin|Qedge123!@#|
|Admin|Qedge12|
|ranga|Qedge123!@#|
||Qedge123!@#|
|Admin||
|Admin|Qedge123!@#|
|||
|Admin|Qedge123!@#|
@Addemp
Scenario Outline:
Validate Add employee with multiple data
Given user navigate url "http://orangehrm.qedgetech.com/" in a browser
When user enter user as "Admin"
And user enter pass as "Qedge123!@#"
And user click login button
Then user should login successfully
And Navigate to Add Employe page
When user enter  fname using"<Firstname>"
When user enter mname  using "<Middlename>"
When user enter  lname using "<Lastname>"
When user captur empid
When user click save button
Then validate empid in table
When user logout application
Examples:
|Firstname|Middlename|Lastname|
|ramu1|sita1|selenium1|
|raju|ravi|selenium1|
|raghu|raju|selenium1|















