public class BankAccount {



    private static int nextId = 1001;
    private final int id;
    private double balance;

    private Customer owner;
    private final Card card;

    public BankAccount(Customer owner, double balance, int pin) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }
        if (balance < 0) {
            throw new IllegalArgumentException("Balance cannot be negative");
        }
        this.id = nextId++;
        this.owner = owner;
        this.balance = balance;
        this.card = new Card("440000000000" + id, pin);
    }

    public int getId() {
        return id;
    }

    public double getBalance() {
        return balance;
    }

    public Customer getOwner() {
        return owner;
    }

    public void setOwner(Customer owner) {
        if (owner == null) {
            throw new IllegalArgumentException("Owner cannot be null");
        }
        this.owner = owner;
    }

    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be positive");
        }
        balance += amount;
    }

    public void withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be positive");
        }
        if (amount > balance) {
            throw new IllegalArgumentException("Not enough money");
        }
        balance -= amount;
    }

    public double monthlyFee() {
        return 2.0;
    }

    public void applyMonthlyFee() {
        changeBalance(-monthlyFee());
    }

    protected void changeBalance(double amount) {
        balance += amount;
    }

    public boolean checkPin(int pin) {
        return card.checkPin(pin);
    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "[ id = " + id
                + ", owner = " + owner
                + ", balance = " + balance
                + ", " + card + " ]";
    }
}
