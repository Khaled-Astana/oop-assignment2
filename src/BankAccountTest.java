


public class BankAccountTest {

    private static int passed = 0;
    private static int failed = 0;

    public static void main(String[] args) {

        Customer khaled = new Customer("Khaled", "+77476777849");

        // Overridden method in SavingsAccount
        SavingsAccount savings = new SavingsAccount(khaled, 1000, 1234, 3.0);
        check("SavingsAccount monthlyFee is 1.0", savings.monthlyFee() == 1.0);

        // Overridden method in CheckingAccount (overdraft)
        CheckingAccount checking = new CheckingAccount(khaled, 100, 5555, 200);
        checking.withdraw(250);
        check("CheckingAccount withdraw allows overdraft", checking.getBalance() == -150.0);

        // Overridden method in StudentSavingsAccount
        StudentSavingsAccount student = new StudentSavingsAccount(khaled, 500, 7777, 5.0);
        check("StudentSavingsAccount monthlyFee() is 0.0", student.monthlyFee() == 0.0);

        // Inherited method on the indirect subclass (deposit from BankAccount)
        student.deposit(100);
        check("StudentSavingsAccount inherits deposit()", student.getBalance() == 600.0);

        // Own method (addInterest in SavingsAccount)
        savings.addInterest();
        check("SavingsAccount addInterest() adds 3%", savings.getBalance() == 1030.0);

        // Aggregation: one Customer shared by two accounts
        khaled.setPhone("+77009998877");
        check("Aggregation: both accounts see the new phone",
                savings.getOwner().getPhone().equals("+77009998877")
                        && checking.getOwner().getPhone().equals("+77009998877"));

        // Composition: each account has its own Card (delegation)
        check("Composition: checkPin() uses the account's own Card",
                savings.checkPin(1234) && !savings.checkPin(5555));

        // Boundary case: withdraw exactly the whole balance
        BankAccount basic = new BankAccount(khaled, 50, 1000);
        basic.withdraw(50);
        check("Boundary: withdraw the whole balance gives 0", basic.getBalance() == 0.0);

        // Invalid case: negative balance throws an exception
        boolean thrown = false;
        try {
            new SavingsAccount(khaled, -10, 1234, 3.0);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }
        check("Invalid: negative balance throws exception", thrown);

        // Invalid case: student limit is 300
        thrown = false;
        try {
            student.withdraw(400);
        } catch (IllegalArgumentException e) {
            thrown = true;
        }
        check("Invalid: student withdraw over 300 throws exception", thrown);
        System.out.println("\nPassed : " + passed + " Failed : " + failed);

    }

    private static void check(String name, boolean okay) {
        if (okay) {
            System.out.println("PASS : " + name);
            passed++;
        } else {
            System.out.println("FAIL : " + name);
            failed++;
        }

    }

}