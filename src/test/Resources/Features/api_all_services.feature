Feature: ParaBank Service-Wise REST API Suite

  Background:
    Given user authenticates via API with "john" and "demo"
    And user fetches customer bank accounts via API

  @API @MiscService @Regression
  Scenario: Misc and JMS Service Endpoints
    When user sets system parameter "loanProvider" to "jms" via MiscService
    Then the API status code should be 200
    When user toggles JMS listener startup and shutdown via MiscService
    Then the API status code should be 200

  @API @AccountService @Smoke @Regression
  Scenario: Account Service Endpoints
    When user fetches details for primary account via AccountService
    Then the API status code should be 200
    When user creates a new savings account via AccountService
    Then the API status code should be 200
    When user deposits 500.0 into primary account via AccountService
    Then the API status code should be 200
    When user withdraws 100.0 from primary account via AccountService
    Then the API status code should be 200
    When user transfers 150.0 from primary account to savings account via AccountService
    Then the API status code should be 200
    When user pays bill of 75.0 to payee "Electric Corp" via AccountService
    Then the API status code should be 200

  @API @CustomerService @Regression
  Scenario: Customer Service Endpoints
    When user fetches customer profile details via CustomerService
    Then the API status code should be 200
    When user updates customer city to "Gurugram" and phone to "9876543210" via CustomerService
    Then the API status code should be 200

  @API @TransactionService @Regression
  Scenario: Transaction Service Endpoints
    Given user deposits 250.0 into primary account via AccountService
    When user fetches all transactions for primary account via TransactionService
    Then the API status code should be 200
    When user fetches transactions by amount 250.0 via TransactionService
    Then the API status code should be 200
    When user fetches transactions on current date via TransactionService
    Then the API status code should be 200
    When user fetches transactions by date range via TransactionService
    Then the API status code should be 200
    When user fetches transactions for month "All" and type "Credit" via TransactionService
    Then the API status code should be 200
    When user fetches single transaction details by extracted transactionId via TransactionService
    Then the API status code should be 200

  @API @LoanService @Smoke @Regression
  Scenario Outline: Loan Service Data-Driven Validation
    When user requests a loan of <loanAmount> with down payment <downPayment> via LoanService
    Then the API status code should be 200

    Examples:
      | loanAmount | downPayment |
      | 5000.0     | 500.0       |
      | 1000.0     | 100.0       |

  @API @PositionService @Regression
  Scenario: Position Service Endpoints
    When user buys 5 shares of "Apple Inc" symbol "AAPL" at 150.0 via PositionService
    Then the API status code should be 200
    When user fetches all positions for customer via PositionService
    Then the API status code should be 200
    When user fetches position details and history by positionId via PositionService
    Then the API status code should be 200
    When user sells 2 shares of position at 155.0 via PositionService
    Then the API status code should be 200