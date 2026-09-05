Feature: Book Seller

  Scenario Outline: Verify that Book filter correct the seller
    Given I am on the commercial website <url>
    When I am navigate to the page <menu>
    And choose the <bookCategory> on the page
    And Pick random the product after filter the seller
    Then the products <seller> should be displayed on the product detail page

    Examples:
    |url                | menu              | seller          |bookCategory|
    |https://tiki.vn/   | Nhà Sách Tiki     | Nhà sách Fahasa |Nhà sách Fahasa|
#    |https://tiki.vn/   | Iphone 18     | Apple iPhone 18|


