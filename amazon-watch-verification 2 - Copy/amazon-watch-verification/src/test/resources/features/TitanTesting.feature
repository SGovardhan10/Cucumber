Feature: Validate Amazon Product Functionality on Amazon website

  Scenario: Open Amazon homepage
    Given I open the Amazon website
    Then I should see the Amazon homepage title

  Scenario: Navigate to Fashion section
    Given I am on the Amazon homepage
    When I click on the Fashion section
    Then I should be redirected to the Fashion page

  Scenario: Select Watches category
    Given I am on the Fashion page
    When I click on the Watches category
    Then I should be redirected to the Watches page

  Scenario: Click on Titan brand
    Given I am on the Watches page
    When I select the Titan brand logo
    Then I should see only Titan watches listed

  Scenario: Verify product before clicking
    Given I am on the Titan watches page
    When I locate the 4th row, 4th watch
    Then I fetch and store the name and price

  Scenario: Click and verify watch details
    Given I have stored the watch name and price
    When I click on the 4th row, 4th watch
    Then I fetch and compare the name and price on the product page

  Scenario: Validate specifications and actions
    Given I am on the watch product page
    Then I fetch the specifications of the watch
    And I check if the Add to Cart button is clickable
    And I check if the Buy Now button is clickable

  Scenario: Search and verify product details
    Given I have Search Bar
    When I search for Titan Edge
    Then I fetch the name and price of the first result
