Feature: Search page validation

  Background:
    Given Navigate to flipkart to search page

  @t
  Scenario: verify the number of test cases

    When Read the file "internalTestCases" using config file

  @t1
  Scenario: verify the number of products found for search product


    When search for product "iphone" in search page
    Then verify the count of product






