@api @user
Feature: Plant API - Regular User
  As a regular User with valid token
  I want to retrieve and search plants via API
  So that I cannot create or delete plants

  @TC_PLT_API_USER_01 @FR-PLT-01
  Scenario: Verify that regular User can retrieve paginated list of plants via API
    Given regular User is authenticated with valid token
    And at least 4 plants exist in the database
    When user sends GET request to "/api/plants/paged" with query "page=0" and "size=2"
    Then response status code is 200
    And response contains first two plants from the list
    And response contains pagination metadata
    And plants are returned with all fields name category price quantity

  @TC_PLT_API_USER_02 @FR-PLT-02
  Scenario: Verify that regular User can search plants by name via API
    Given regular user is authenticated with valid token
    And plants "Rose Red", "Rose Pink", and "Tulip" exist in database
    When user sends GET request to "/api/plants/paged" with query "name=Rose" and "page=0" and "size=10"
    Then response status code is 200
    And response contains only plants with "Rose" in name
    And "Rose Red" is in the response
    And "Rose Pink" is in the response
    And "Tulip" is NOT in the response

  @TC_PLT_API_USER_03 @FR-PLT-03
  Scenario: Verify that regular User can filter plants by category via API
    Given regular user is authenticated with valid token
    And plants exist in category "Flowering" with id 3 and "Succulent" with id 4
    When user sends GET request to "/api/plants/paged" with query "categoryId=3" and "page=0" and "size=10"
    Then response status code is 200
    And response contains only plants from category "Flowering"
    And all returned plants have category with id 3 and name "Flowering"
    And no plants from "Succulent" category are returned

  @TC_PLT_API_USER_04 @FR-PLT-06
  Scenario: Verify that a user is not allowed to create a new plant using the API
    Given User is authenticated with valid User role access token
    And at least one sub-category exists in the system
    When user sends POST request to "/api/plants/category/3" with valid plant body
    Then response status code is 403
    And response contains status 403 and error "Forbidden" and path "/api/plants/category/3"
    And new plant is NOT saved to database

  @TC_PLT_API_USER_05 @FR-PLT-09
  Scenario: Verify that a user is not allowed to delete plants using the API
    Given User is authenticated with valid User role access token
    And at least one plant exists with id 1
    When user sends DELETE request to "/api/plants/1"
    Then response status code is 403
    And response contains status 403 and error "Forbidden" and path "/api/plants/1"
    And plant is NOT deleted from the database
