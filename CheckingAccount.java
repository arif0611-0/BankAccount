package bankaccount;

public class CheckingAccount extends BankAccount {

    // Interest Rate
    private double interestRate;

    // Setter
    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    // Getter
    public double getInterestRate() {
        return interestRate;
    }

    // Process Withdrawal
    public void processWithdrawal(double amount) {

        withdrawal(amount);

        if (getBalance() < 0) {

            withdrawal(30);

            System.out.println("Overdraft! A $30 fee has been assessed.");
            System.out.println("Current Balance: $" + getBalance());

        } else {

            System.out.println("Withdrawal Successful.");
            System.out.println("Current Balance: $" + getBalance());

        }

    }

    // Display Account
    public void displayAccount() {

        accountSummary();

        System.out.println("Interest Rate: " + interestRate + "%");

    }

}
