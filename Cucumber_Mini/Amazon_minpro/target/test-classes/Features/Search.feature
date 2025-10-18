Feature: Search product functionality

Scenario: Title of your scenario
	Given user opens the browser
  When launch amazon "https://www.amazon.in/"
  And user searches for "<item>"
  Then Product containing the title as item name
  And user closes the browser


    Examples: 
      | item    |
      | watches |
      | shoes   |
      | Laptop  |
