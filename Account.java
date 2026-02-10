public class Account {
    private String accountNumber;
    private Double balance;
    private AccountState accountState;

    public Account(String accountNumber, Double balance) {
        this.accountNumber = accountNumber;
        this.balance = balance;
        // Default starting state
        this.accountState = new ActiveState();
    }

    // Delegate methods to the state object
    public void deposit(Double amount) {
        accountState.deposit(this, amount);
    }

    public void withdraw(Double amount) {
        accountState.withdraw(this, amount);
    }

    public void suspend() {
        accountState.suspend(this);
    }

    public void activate() {
        accountState.activate(this);
    }

    public void close() {
        accountState.close(this);
    }

    // Getters and Setters
    public void setState(AccountState state) {
        this.accountState = state;
    }

    public Double getBalance() {
        return balance;
    }

    public void setBalance(Double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account Number: " + accountNumber + " | Balance: " + balance;
    }
}