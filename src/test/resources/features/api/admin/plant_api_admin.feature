@api @admin
Feature: Plant API - Admin
  As an Admin with valid token
  I want to create, update, and delete plants via API
  So that I can manage the plant catalog

  @TC_PLT_API_ADMIN_01 @FR-PLT-06
  Scenario: Verify that Admin can successfully create a new plant via API with valid data
    Given Admin user is authenticated with valid token
    And at least one sub-category exists in the system
    When admin sends POST request to "/api/plants/category/3" with valid plant body for "Anthurium"
    Then response status code is 201
    And response contains created plant object with generated ID
    And response contains success message "Plant created successfully"
    And new plant is saved to database

  @TC_PLT_API_ADMIN_02 @FR-PLT-12
  Scenario: Verify that the system validates Quantity as mandatory when adding a new plant via API
    Given Admin user is authenticated with valid token
    When admin sends POST request to "/api/plants/category/3" with plant body without Quantity field
    Then response status code is 400
    And response contains message "Validation failed" and error "BAD_REQUEST"
    And response details contain "quantity" "Quantity is required"
    And new plant is NOT saved to database

  @TC_PLT_API_ADMIN_03 @FR-PLT-09
  Scenario: Verify that Admin can successfully delete a plant via API
    Given Admin user is authenticated with valid token
    And plant with Id 1 exists in the system
    When admin sends DELETE request to "/api/plants/1"
    Then response status code is 204
    And response contains success message "Plant deleted successfully"
    When user sends GET request to "/api/plants/1"
    Then response status code is 404
    And response contains message "Plant not found: 1" and error "NOT_FOUND"

  @TC_PLT_API_ADMIN_04 @FR-PLT-08
  Scenario: Verify that Admin can successfully update Category of an existing plant via API
    Given Admin user is authenticated with valid token
    And two sub-categories exist Flowering id 3 and Succulent id 4
    And plant with id 1 exists with name "Lily" price 1220 quantity 8 category Flowering
    When admin sends PUT request to "/api/plants/1" with updated category to Succulent id 4
    Then response status code is 200
    And response contains updated plant object with new category
    And response contains success message "Plant updated successfully"
    When user sends GET request to "/api/plants/1"
    Then retrieved plant has categoryId 4 Succulent

  @TC_PLT_API_ADMIN_05 @FR-PLT-13
  Scenario: Verify that new plant create API rejects parent categories
    Given Admin user is authenticated with valid token
    And parent category "Indoor" with id 1 exists in the system
    When admin sends POST request to "/api/plants/category/1" with valid plant body for "Sunflower"
    Then response status code is 400
    And response contains message "Plants can only be added to sub-categories" and error "BAD_REQUEST"
    And new plant is NOT saved to database
