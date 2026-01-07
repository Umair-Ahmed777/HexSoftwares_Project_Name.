package Banking;

public class BankAccount {

	private String accountNumber;
	private double balance;

	public BankAccount(String accountNumber) {
		this.accountNumber = accountNumber;
		this.balance = 0.0;
	}

	public void deposit(double amount) {
		if (amount <= 0) {
			System.out.println("Deposit amount must be greater than zero.");
			return;
		}
		balance += amount;
		System.out.println("Amount deposited successfully.");
	}

	public void withdraw(double amount) {
		if (amount <= 0) {
			System.out.println("Withdrawal amount must be greater than zero.");
			return;
		}

		if (amount > balance) {
			System.out.println("Insufficient balance. Withdrawal denied.");
		} else {
			balance -= amount;
			System.out.println("Amount withdrawn successfully.");
		}
	}

	public double getBalance() {
		return balance;
	}

	public String getAccountNumber() {
		return accountNumber;
	}
}
