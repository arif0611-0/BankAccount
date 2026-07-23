package bankaccount;

public class TestBankAccount {

    public static void main(String[] args) {

        CheckingAccount account = new CheckingAccount();

        account.setFirstName("John");
        account.setLastName("Smith");
        account.setAccountID(12345);
        account.setInterestRate(2.5);

        account.deposit(500);

        System.out.println("Initial Account");
        account.displayAccount();

        System.out.println();

        System.out.println("Withdraw $50");
        account.processWithdrawal(50);

        System.out.println();

        System.out.println("Withdraw $100");
        account.processWithdrawal(100);

        System.out.println();

        System.out.println("Final Account Information");
        account.displayAccount();

    }

}
