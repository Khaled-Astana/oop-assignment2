public class CheckingAccount extends BankAccount {

    private double overdraftLimit;

    public CheckingAccount(Customer owner, double balance, int pin, double overdraftLimit) {
        super(owner , balance , pin);
        if (overdraftLimit < 0 || overdraftLimit > 1000) {
            throw new IllegalArgumentException("  Overdraft limit must be between 0 and 1000");
        }
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit() {
        return overdraftLimit;
    }


    public boolean isOverdrawn() {
        return getBalance() < 0;
    }

    @Override
    public double monthlyFee() {
        return 5.0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException(" Amount must be positive ");
        }
        if (amount > getBalance() + overdraftLimit) {
            throw new IllegalArgumentException(" Overdraft limit exceeded ");
        }
        changeBalance(-amount);
    }

    @Override
    public String toString() {
        return super.toString() + " overdraft = " + overdraftLimit;
    }
}