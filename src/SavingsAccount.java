public class SavingsAccount extends BankAccount {

    private double interestRate;   // percent, e.g. 3.0 = 3%

    public SavingsAccount(Customer owner, double balance, int pin, double interestRate) {

        super(owner, balance, pin);

        if (interestRate <= 0 || interestRate > 20) {
            throw new IllegalArgumentException("Interest rate must be between 0 and 20");
        }
        this.interestRate = interestRate;

    }

    public double getInterestRate() {
        return interestRate;
    }


    public void addInterest() {
        changeBalance(getBalance() * interestRate / 100);
    }

    @Override
    public double monthlyFee() {
        return 1.0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 1000) {
            throw new IllegalArgumentException("Savings limit is 1000 per withdraw");
        }
        super.withdraw(amount);
    }

    @Override
    public String toString() {
        return super.toString() + " interest = " + interestRate + " % ";

    }

}