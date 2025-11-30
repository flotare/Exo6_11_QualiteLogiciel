package com.imt.mines.bank.bdd;

import static org.junit.Assert.assertEquals;
import bankAccountApp.BankAccount;  // adapte selon ton package réel
import io.cucumber.java.en.Given;
import io.cucumber.java.en.When;
import io.cucumber.java.en.Then;

public class BankAccountBasicSteps {

    private BankAccount account;
    private int observedBalance;

    @Given("I have a new bank account")
    public void i_have_a_new_bank_account() {
        // TODO: create a new bank account with initial balance 0
        account = new BankAccount(0, 0.0, "2025-01-01", null); // initial balance 0
    }

    @When("I check its balance")
    public void i_check_its_balance() {
        // TODO: read the balance from the account
        observedBalance = (int) account.getBalance();
    }

    @Then("the balance should be {int}")
    public void the_balance_should_be(Integer expected) {
        // TODO: assert that observedBalance equals expected
        assertEquals(expected.intValue(), observedBalance);
    }
}
