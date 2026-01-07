package Banking;

import java.util.Scanner;

public class Main {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter customer name: ");
		String name = sc.nextLine();

		Customer customer = new Customer(name);

		int choice;

		do {
			System.out.println("\n--- Simple Banking System ---");
			System.out.println("1. Create New Account");
			System.out.println("2. Deposit Money");
			System.out.println("3. Withdraw Money");
			System.out.println("4. Check Balance");
			System.out.println("5. View All Accounts");
			System.out.println("0. Exit");
			System.out.print("Enter choice: ");

			choice = sc.nextInt();
			sc.nextLine(); // clear buffer

			switch (choice) {

			case 1:
				System.out.print("Enter new account number: ");
				String accNo = sc.nextLine();
				customer.addAccount(accNo);
				break;

			case 2:
				System.out.print("Enter account number: ");
				accNo = sc.nextLine();
				BankAccount depAcc = customer.getAccount(accNo);

				if (depAcc != null) {
					System.out.print("Enter amount to deposit: ");
					double amt = sc.nextDouble();
					depAcc.deposit(amt);
				} else {
					System.out.println("Account not found.");
				}
				break;

			case 3:
				System.out.print("Enter account number: ");
				accNo = sc.nextLine();
				BankAccount witAcc = customer.getAccount(accNo);

				if (witAcc != null) {
					System.out.print("Enter amount to withdraw: ");
					double amt = sc.nextDouble();
					witAcc.withdraw(amt);
				} else {
					System.out.println("Account not found.");
				}
				break;

			case 4:
				System.out.print("Enter account number: ");
				accNo = sc.nextLine();
				BankAccount balAcc = customer.getAccount(accNo);

				if (balAcc != null) {
					System.out.println("Balance: " + balAcc.getBalance());
				} else {
					System.out.println("Account not found.");
				}
				break;

			case 5:
				customer.showAccounts();
				break;

			case 0:
				System.out.println("Thank you for using the banking system.");
				break;

			default:
				System.out.println("Invalid choice.");
			}

		} while (choice != 0);

		sc.close();
	}
}
