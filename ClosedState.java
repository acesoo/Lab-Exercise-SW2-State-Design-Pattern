public class ClosedState implements AccountState {
    @Override
    public void deposit(Account account, Double amount) {
        System.out.println("Transaction denied: Account is closed.");
    }

    @Override
    public void withdraw(Account account, Double amount) {
        System.out.println("Transaction denied: Account is closed.");
    }

    @Override
    public void activate(Account account) {
        System.out.println("Error: Cannot activate a closed account.");
    }

    @Override
    public void suspend(Account account) {
        System.out.println("Error: Cannot suspend a closed account.");
    }

    @Override
    public void close(Account account) {
        System.out.println("Account is already closed.");
    }
}