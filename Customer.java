package Banking;

import java.util.ArrayList;

public class Customer {

	private String name;
	private ArrayList<BankAccount> accounts;

	public Customer(String name) {
		this.name = name;
		this.accounts = new ArrayList<>();
	}

	public void addAccount(String accountNumber) {
		accounts.add(new BankAccount(accountNumber));
		System.out.println("Account created successfully.");
	}

	public BankAccount getAccount(String accountNumber) {
		for (BankAccount acc : accounts) {
			if (acc.getAccountNumber().equals(accountNumber)) {
				return acc;
			}
		}
		return null;
	}

	public void showAccounts() {
		if (accounts.isEmpty()) {
			System.out.println("No accounts found.");
			return;
		}

		System.out.println("Accounts:");
		for (BankAccount acc : accounts) {
			System.out.println("- " + acc.getAccountNumber());
		}
	}

	public String getName() {
		return name;
	}
}
