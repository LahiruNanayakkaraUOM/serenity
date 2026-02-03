@ui @admin @FR-PLT-10
Feature: Plant List - Admin Actions and Add Plant
  As an Admin
  I want to add, edit, and delete plants
  So that I can manage the plant catalog

  @TC_PLT_UI_ADMIN_01
  Scenario: Verify that "Add a Plant" button is only visible to admin
    Given accounts exist for Admin and User roles
    When user logs in with Admin credentials
    And user navigates to Plant List page
    Then "Add a Plant" button is visible
    When user logs out
    Then user is redirected to Login page
    When user logs in with User credentials
    And user navigates to Plant List page
    Then "Add a Plant" button is NOT visible

  @TC_PLT_UI_ADMIN_02 @FR-PLT-07
  Scenario: Verify that "Edit" action for plants is only visible to admin
    Given accounts exist for Admin and User roles
    And at least one plant exists in the system
    When user logs in with Admin credentials
    And user navigates to Plant List page
    Then "Edit" action is visible under Actions column for each plant
    When user logs out
    And user logs in with User credentials
    And user navigates to Plant List page
    Then "Edit" action is NOT visible under Actions column for any plant

  @TC_PLT_UI_ADMIN_03 @FR-PLT-07
  Scenario: Verify that "Delete" action for plants is only visible to admin
    Given accounts exist for Admin and User roles
    And at least one plant exists in the system
    When user logs in with Admin credentials
    And user navigates to Plant List page
    Then "Delete" action is visible under Actions column for each plant
    When user logs out
    And user logs in with User credentials
    And user navigates to Plant List page
    Then "Delete" action is NOT visible under Actions column for any plant

  @TC_PLT_UI_ADMIN_04 @FR-PLT-06
  Scenario: Verify that Admin can successfully add new plants with valid inputs
    Given Admin is logged in
    And at least one sub-category exists
    When user clicks on "Add a Plant" button
    And user enters valid plant name
    And user selects a sub-category
    And user enters valid price
    And user enters valid quantity
    And user clicks Save button
    Then Admin is redirected to Plants list page
    And new plant is displayed in the list

  @TC_PLT_UI_ADMIN_05 @FR-PLT-12
  Scenario: Verify validation error when plant name length is less than minimum while adding
    Given Admin is logged in
    And at least one sub-category exists
    And Admin is on Add a Plant page
    When user enters a plant name with less than 3 characters
    And user selects a valid sub-category
    And user enters a valid price
    And user enters a valid quantity
    And user clicks Save
    Then name length validation error message is visible below the field
    And plant is NOT saved

  @TC_PLT_UI_ADMIN_06 @FR-PLT-12
  Scenario: Verify that Admin is redirected to Plant List when clicking Cancel from Add a Plant page
    Given Admin is logged in
    And Admin is on Add a Plant page
    When user clicks on "Cancel" button
    Then Admin is redirected to Plant List page
