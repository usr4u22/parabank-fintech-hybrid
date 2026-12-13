Feature: ParaBank End-to-End Fintech Hybrid Flows (API + UI)

  @Hybrid @Smoke @Regression
  Scenario: Create Account via API, Transfer Funds via UI, Verify Ledger via API
    Given user authenticates via API with "john" and "demo"
    And user fetches customer bank accounts via API
    When user creates a new savings account via API
    And user logs into ParaBank web application with "john" and "demo"
    Then Accounts Overview UI should display the newly created savings account
    When user transfers "100" from primary account to savings account on UI
    Then Transfer Complete confirmation should appear on UI
    And transaction history API should show amount 100.0 for primary account