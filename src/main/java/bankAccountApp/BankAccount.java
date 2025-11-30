/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package bankAccountApp;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Scanner;

import java.io.File;
import java.io.FileWriter;



/**
 *
 * @author jay
 */
public class BankAccount {

	private Person accountHolder;
	private double balance = 0;
	private String dateCreated;
	private double withdrawLimit = 0;
	private boolean success;
	private double initMoneyAmount = 0;
	private int accountNumber = 0;
	private double amountWithdrawn = 0;

	public BankAccount() {
		// Person Person = new Person();
		initMoneyAmount = 0;
		this.withdrawLimit = 0;
		this.balance = 0;
		this.dateCreated = "";
		this.accountHolder = null;
		this.accountNumber = 0;
	}

	/**
	 * @return the accountHolder
	 */
	public BankAccount(double newInitMoneyAmount, double newWithdrawlimit, String newDateCreated, Person initHolder) {

		initMoneyAmount = newInitMoneyAmount;
		balance = newInitMoneyAmount;
		withdrawLimit = newWithdrawlimit;
		dateCreated = newDateCreated;
		accountNumber = 0;
		accountHolder = initHolder;
	}

	public BankAccount(int accountNumber, double balance, String dateCreated, Person accountHolder) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.initMoneyAmount = balance;    // initial balance
		this.withdrawLimit = 0;            // on peut setter ensuite si besoin
		this.dateCreated = dateCreated;
		this.accountHolder = accountHolder;
		this.amountWithdrawn = 0;          // important pour la limite cumulative
	}

	public BankAccount(int accountNumber, double balance, String dateCreated, Person accountHolder, double withdrawLimit) {
		this.accountNumber = accountNumber;
		this.balance = balance;
		this.initMoneyAmount = balance;
		this.withdrawLimit = withdrawLimit;  // 🔹 important
		this.dateCreated = dateCreated;
		this.accountHolder = accountHolder;
		this.amountWithdrawn = 0;
	}


	public Person getAccountHolder() {
		// accountHolder = acc.getAccountHolder(acc);

		return accountHolder;
	}

	/**
	 * @param accountHolder the accountHolder to set
	 */
	public void setAccountHolder(Person accountHolder) {

		if (accountHolder != null) {
			this.accountHolder = accountHolder;
		}
		// accountHolder = Person.getName() ;
	}

	/**
	 * @return the balance
	 */
	public double getBalance() {
		return balance;
	}

	/**
	 * @param balance the balance to set
	 */
	private void setBalance(double balance) {

		this.balance = balance;
	}

	/**
	 * @return the dateCreated
	 */
	public String getDateCreated() {
		return dateCreated;
	}

	/**
	 * @param dateCreated the dateCreated to set
	 */
	private void setDateCreated(String dateCreated) {
		this.dateCreated = dateCreated;
	}

	/**
	 * @return the withdrawLimit
	 */
	public double getWithdrawLimit() {
		return withdrawLimit;
	}

	/**
	 * @param withdrawLimit the withdrawLimit to set
	 */
	public void setWithdrawLimit(double withdrawLimit) {
		this.withdrawLimit = withdrawLimit;
	}

	public double getAmountWithdrawn() {
		return amountWithdrawn;
	}
	
	public void depositMoney(double depositAmount) {
		if (depositAmount >= 0) {
			balance = balance + depositAmount;
		}
	}

	public boolean withdrawMoney(double withdrawAmount) {
		// Refuse tout retrait négatif ou nul
		if (withdrawAmount <= 0) {
			return false;
		}

		// Vérifie que le retrait ne dépasse pas le solde
		if (withdrawAmount > balance) {
			return false;
		}

		// Vérifie que le retrait cumulatif ne dépasse pas la limite
		if (amountWithdrawn + withdrawAmount > withdrawLimit) {
			return false;
		}

		// Retrait autorisé
		balance -= withdrawAmount;
		amountWithdrawn += withdrawAmount;
		return true;
	}
	public void setAccountNumber(int accNumber) {
		accountNumber = accNumber;

	}

	public int getAccountNumber() {

		return accountNumber;
	}

	public double getInitMoneyAmount() {
		return initMoneyAmount;
	}

	public int loadFromText(String filePath) {
		int accountsLoaded = 0;

		try (Scanner fileScanner = new Scanner(new File(filePath))) {
			while (fileScanner.hasNextLine()) {
				String line = fileScanner.nextLine();
				String[] tokens = line.split(" ");

				if (tokens.length != 12) continue; // sécurité

				BankAccount tmpAccount = new BankAccount();
				tmpAccount.setAccountNumber(Integer.parseInt(tokens[0]));
				tmpAccount.setBalance(Double.parseDouble(tokens[1]));
				tmpAccount.setWithdrawLimit(Double.parseDouble(tokens[2]));
				tmpAccount.setDateCreated(tokens[3]);

				String name = tokens[4];
				char gender = tokens[5].charAt(0);
				int age = Integer.parseInt(tokens[6]);
				float weight = Float.parseFloat(tokens[7]);
				float height = Float.parseFloat(tokens[8]);
				String hairColor = tokens[9];
				String eyeColor = tokens[10];
				String email = tokens[11];

				String personStr = name + Person.DELIM + gender + Person.DELIM + age + Person.DELIM
						+ height + Person.DELIM + weight + Person.DELIM + hairColor + Person.DELIM
						+ eyeColor + Person.DELIM + email;

				tmpAccount.setAccountHolder(new Person(personStr));

				accountsLoaded++; // ✅ on incrémente pour chaque compte
			}
		} catch (Exception e) {
			System.out.println("Error reading file: " + e.getMessage());
		}

		return accountsLoaded;
	}


	public String toString() {

		String bankInfo = "Your Account number is " + accountNumber + " " + "Your Balance is: " + balance + " "
				+ "Date account created is: " + dateCreated + " " + "Withdraw limit is: " + withdrawLimit + " "
				+ "Your account holder info is: " + accountHolder;

		return bankInfo;
	}

	public String convertToText(BankAccount tmp) {

		String AccountsInfo =  tmp.getAccountNumber() + Person.DELIM + tmp.getBalance() + Person.DELIM
				+ tmp.getWithdrawLimit() + Person.DELIM + tmp.getDateCreated() + Person.DELIM + tmp.getAccountHolder();
		// allAccountInfo += AccountsInfo;

		return AccountsInfo;
	}
}
