
Feature: Verify the Booking.com application
Scenario: verify the search results with validdata 
Given User is in application
And user closes the sign-in page
And user enters the destination in search box
And user selects the dates 
When user clicks the search button
Then relevant results will be displayed 

Scenario: verify the sort and filter functionality
Given user opens the filter section
And user slides the min and max price range
And user selects the property type
And user selects the free cancellation
When user user clicks the show results button 
Then results related to filter option will be displayed
And user clicks the sort button 
When the sort option is selected 
Then results for sort option will be displayed  
