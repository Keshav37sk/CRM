
Feature: To validate Tasks functionality of FreeCrm application

Background: Validate login with valid data #using DataTable
	  Given User is on home page
		When User clicks the login option
		And User enters valid username and password
		    | username               | password |
				|rakeshjain3499@gmail.com|Rakesh1234|
		And Clicks on login option
		Then Login successful 
	  When User clicks on tasks option
	  Then user should navigate to the Tasks page

@validateCreateTaskButton
Scenario: validate Create button functionality in tasks page
    When user click on create button
    Then user should see a form to create a new task

@CreateNewTask
Scenario: User creates a new task
    When user click on the Create Task button
    Then user should see the Create new Task form
    And user fill the task details from Excel file
    And user select the due date and close date from the date picker
    And user click the Save button
    Then the new task should be created successfully

@ViewTaskDetails
Scenario: View task details
    When user click on the eye icon of newly created task
    Then user should see the task details page

@EditTask
Scenario: Edit the task details and make it private
    When user click on the Edit icon of newly created task
    Then user should navigate to edit task page
    And user click on Accecss button and make it private
    And user select allowed access
    And user click on save button
    Then the user should see the Edited task details page

@DeleteTask
Scenario: Delete the newly created task
     When user click on delete icon of newly created task
     Then user get Pop-up message of Confirm Deletion
     And user click on delete button
     Then task should be delete



















