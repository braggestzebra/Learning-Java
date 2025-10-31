package OOP;

public class BankAccount {
    String accountNumber;
    String accountHolderName;
    Double balance;
    String bankName;
    String accType;
    String branch;
    Integer pin;
    boolean isActive;

    public BankAccount(){}
    // it will not read as a duplicate constructor as there is no paramter on the constructor

    public BankAccount(String bankName, String accountHolderName){
        // as there are 2 parameter it is not duplicate constructor
        this.bankName = bankName;
        this.accountHolderName = accountHolderName;
        this.balance = 0.00;
        this.isActive = true;
    }
    public BankAccount(String bankName, String accountHolderName, Double balance){
        this.bankName = bankName;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
        this.isActive = true;
    }

    public void createNewAccount(){
        System.out.println("Account created successfully.");
    }

    public void closeAccount(){
        this.isActive = false;
        System.out.println("Account closed successfully.");
    }

    public void deposit(double amount){
        this.balance += amount;
        System.out.println("Deposited: $" + amount);
    }

    public void withdraw(Double amount){
        if (this.balance < amount){
            System.out.println("Insufficient Funds");
        } else {
            this.balance -= amount;
            System.out.println("Withdrawal Successful. Please collect your money");
        }
    }

    public void fundTransfer(double amount, BankAccount receiver){
        if (this.balance >= amount){
            this.balance -= amount;
            receiver.balance += amount;
            System.out.println("Transferred $" + amount + " to " + receiver.accountHolderName);
        } else {
            System.out.println("Insufficient funds to transfer.");
        }
    }

    public static void main(String[] args){
        BankAccount bishalAccount = new BankAccount("Bank of America", "Bishal Shrestha", 5000000.00);
        System.out.println("Account Holder: " + bishalAccount.accountHolderName);
        System.out.println("Bank: " + bishalAccount.bankName);
        System.out.println("Balance: $" + bishalAccount.balance);

        bishalAccount.deposit(1000);
        bishalAccount.withdraw(500.00);

        BankAccount alinaAccount = new BankAccount("Bank of America", "Alina Shrestha", 1000.00);
        bishalAccount.fundTransfer(1500, alinaAccount);
    }
}
