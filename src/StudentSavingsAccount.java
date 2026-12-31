public class StudentSavingsAccount extends SavingsAccount {

    public StudentSavingsAccount(Customer owner, double balance, int pin, double interestRate) {
        super(owner, balance, pin, interestRate);
    }

    @Override
    public double monthlyFee() {
        return 0.0;
    }

    @Override
    public void withdraw(double amount) {
        if (amount > 300) {
            throw new IllegalArgumentException(" Student limit is 300 per withdraw ");
        }
        super.withdraw(amount);
    }
}