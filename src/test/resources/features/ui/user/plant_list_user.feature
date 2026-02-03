@ui @user @TC_PLT_UI_USER_01 @FR-PLT-02
Feature: Plant List - User Search and Filter
  As a logged-in User on the Plant List page
  I want to search and filter plants
  So that I can find plants by name and category

  Background:
    Given user is logged in
    And user is on Plant List page

  @TC_PLT_UI_USER_01
  Scenario: Verify that User can use search functionality to find plants by name
    Given plants "Rose", "Tulip", and "Cactus" exist in the system
    When user enters "Rose" in the search field
    And user presses Enter or clicks Search button
    Then search results display only plants with "Rose" in name
    And plants "Tulip" and "Cactus" are not displayed
    When user clears the search field
    Then all plants including "Rose", "Tulip", "Cactus" are displayed again

  @TC_PLT_UI_USER_02
  Scenario: Verify that the system displays "No plants found" when no plants match the search
    Given no plants contain "Rose" in their names
    When user enters "Rose" in the search field
    And user presses Enter or clicks Search button
    Then search results display no records
    And system displays the message "No plants found"
    When user clears the search field
    Then all plants are displayed again

  @TC_PLT_UI_USER_03 @FR-PLT-03
  Scenario: Verify that User can filter plants by category and see filtered results
    Given plants exist in categories "Flowering Plants" and "Succulents"
    When user clicks on Category filter dropdown
    And user selects "Flowering Plants" from dropdown
    And user clicks Search
    Then only plants from "Flowering Plants" category are displayed
    And plants from "Succulents" category are not displayed
    When user selects "All Categories"
    Then all plants from all categories are displayed

  @TC_PLT_UI_USER_04 @FR-PLT-03
  Scenario: Verify that the system displays "No plants found" when no plants exist for selected category
    Given no plants exist for the category "Flowering"
    When user clicks on Category filter dropdown
    And user selects "Flowering" from dropdown
    And user clicks Search
    Then search results display no records
    And system displays the message "No plants found"
    When user selects "All Categories" from the category dropdown
    Then all plants from all categories are displayed again

  @TC_PLT_UI_USER_05 @FR-PLT-04
  Scenario: Verify that User can sort plants by Price and see sorted results
    Given plants exist with various prices
    When user clicks on "Price" column header
    Then sort indicator shows ascending order
    And plants are sorted by price from lowest to highest
    When user clicks on "Price" column header again
    Then sort indicator shows descending order
    And plants are sorted by price from highest to lowest

  @TC_PLT_UI_USER_06 @FR-PLT-05
  Scenario: Verify that User can see "Low" badge for plants with quantity below 5
    Given plant "Orchid" exists with Quantity "2"
    Then "Low" badge is visible near the quantity for "Orchid"
    And badge is styled distinctly with red or orange color
    And badge text reads "Low"

  @TC_PLT_UI_USER_07 @FR-PLT-05
  Scenario: Verify that User cannot see "Low" badge for plants with quantity >= 5
    Given plant "Bamboo" exists with Quantity "15"
    Then "Low" badge is NOT visible for "Bamboo"
