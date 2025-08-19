public class SavingsAccount {
public double balance;
public double interestRate = 0.01;
 public String name;

 public void displayCustomer()
{
System.out.println("Customer name: "+ name);
System.out.println("Balance: " + balance);
System.out.println("Interest Rate: " + interestRate);
System.out.println("Interest earned: " + (balance * interestRate));
System.out.println("Total amount after interest: " + (balance + (balance * interestRate)));


}


}
