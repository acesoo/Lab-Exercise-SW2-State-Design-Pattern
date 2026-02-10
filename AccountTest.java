public class AccountTest {
    public static void main(String[] args) {

        // Set account to active state by default upon creation
        Account myAccount = new Account("1234", 10000.0); 

        // Already active
        myAccount.activate(); // Displays "Account is already active."

        // Suspend the account
        myAccount.suspend(); // Displays "Account suspended!"

        // Activate the account
        myAccount.activate(); // Displays "Account activated!"
        
        // Deposit to the account
        // Updates balance and displays account number and current balance via toString()
        myAccount.deposit(1000.0); 

        // Withdraw from the account
        // Updates balance and displays account number and current balance via toString()
        myAccount.withdraw(100.0); 

        // Close the account
        myAccount.close(); // Displays "Account closed!"

        // Attempt to Activate the closed account
        myAccount.activate(); // Displays "Error: Cannot activate a closed account."    

        // Attempt to Suspend the closed account
        myAccount.suspend(); // Displays "Error: Cannot suspend a closed account."

        // Attempt to Withdraw from the closed account
        // Displays "Transaction denied: Account is closed." and the current balance
        myAccount.withdraw(500.0); 

        // Attempt to Deposit to the closed account
        // Displays "Transaction denied: Account is closed." and the current balance
        myAccount.deposit(1000.0); 
    }
}