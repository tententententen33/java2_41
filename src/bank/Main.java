package bank;
class BankAccount {
	private int balance;
	
	public BankAccount(int initialBalance) {
		this.balance = initialBalance;
	}
	
	public void deposit(int amount) {
		if(amount > 0) balance += amount;
	}
	
	public void withdraw(int amount) {
		if(amount > 0 && amount <= balance) balance -= amount;
	}
	
	public int getBalance() {
		return balance;
	}
	
}
public class Main {
	public static void main(String[] args) {
		BankAccount acc = new BankAccount(1000);
		acc.deposit(500);
		acc.withdraw(2000);
		System.out.println("残高:" + acc.getBalance());
	}
}
