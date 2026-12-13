Feature: ParaBank Web UI Complete Page Object Suite

  @UI @RegisterPage @Regression
  Scenario: Register New Customer Page Flow
    Given user opens ParaBank web application
    When user registers a new unique customer on Register Page
    Then Registration welcome confirmation should be displayed

  @UI @AccountsOverviewPage @Smoke @Regression
  Scenario: Login and Accounts Overview Page Verification
    Given user opens ParaBank web application
    When user logs into ParaBank web application with "john" and "demo"
    Then Accounts Overview page and balance table should be visible

  @UI @OpenNewAccountPage @Regression
  Scenario: Open New Account Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    When user opens a new "SAVINGS" account on Open New Account Page
    Then a valid new account number should be generated on UI

  @UI @TransferFundsPage @Smoke @Regression
  Scenario: Transfer Funds Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    And user opens a new "SAVINGS" account on Open New Account Page
    When user transfers "50" from primary account to newly opened UI account
    Then Transfer Complete confirmation should appear on UI

  @UI @BillPayPage @DataDriven @Regression
  Scenario Outline: Data-Driven Bill Pay Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    When user submits bill payment of "<amount>" to "<payeeName>" account "<accountNumber>" on Bill Pay Page
    Then Bill Payment Complete confirmation should appear on UI

    Examples:
      | payeeName      | accountNumber | amount |
      | Airtel Fiber   | 998877        | 45     |
      | Tata Power     | 112233        | 120    |

  @UI @FindTransactionsPage @Regression
  Scenario: Find Transactions Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    When user searches transactions by amount "50" on Find Transactions Page
    Then Transaction Results table should be displayed on UI

  @UI @UpdateProfilePage @Regression
  Scenario: Update Contact Info Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    When user updates phone number to "9123456789" on Update Contact Info Page
    Then Profile Updated confirmation should appear on UI

  @UI @RequestLoanPage @Regression
  Scenario: Request Loan Page Flow
    Given user opens ParaBank web application
    And user logs into ParaBank web application with "john" and "demo"
    When user applies for a loan of "2000" with down payment "200" on Request Loan Page
    Then Loan Request Processed status should be displayed on UI