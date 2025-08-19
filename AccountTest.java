public class AccountTest {
    public static void main(String[] args) {
        SavingsAccount account = new SavingsAccount();
        account.name = "Nata Parahita";
        account.balance = 1000.0;
        account.interestRate = 0.05;

        account.displayCustomer();

        SavingsAccount account2 = new SavingsAccount();
        account2.name = "Bagus Wira";
        account2.balance = 2000.0;
        account2.interestRate = 0.03;

        account2.displayCustomer();
    }
}
