Feature: Verify Today's Deals on Amazon

Scenario: Validate product names on Today Deals 
	Given user opens the browser
  When launch amazon "https://www.amazon.in/"
	Then page title should contain "Amazon"
  When user cliks on todays deals
  Then page title should contain "Amazon.in Great Indian Festival"
  When user opens first product
  Then product name should be visible
  When user navigate back and click secound product
  Then product name should be visible
  And user closes the browser
    