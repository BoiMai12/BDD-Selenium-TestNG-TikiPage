Feature: Tiki Search

  @sanity
  Scenario Outline: Homepage - verify the search function
    Given I am on the commercial website <url>
    When I search product <product_search>
    Then the products <result_search> should be displayed on the Result page

    Examples:
    |url                | product_search| result_search  |
    |https://tiki.vn/   | Iphone 17     | Apple iPhone 17|
#    |https://tiki.vn/   | Iphone 18     | Apple iPhone 18|


