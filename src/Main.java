public class Main {
    public static void main(String[] args) {

        Card c = new Card("4400123456789012", 1234);
        c.block(1234);
        System.out.println(c.isBlocked());
        c.unblock(1234);
        System.out.println(c.isBlocked());



        Customer khaled = new Customer("Khaled", "+77001112233");
        System.out.println(khaled);
        khaled.setPhone("+77009998877");
        System.out.println(khaled);

        BankAccount a = new BankAccount(khaled, 500, 1234);
        System.out.println(a.toString());


        SavingsAccount s = new SavingsAccount(khaled, 1000, 4321, 3.0);

        System.out.println(s);
        s.addInterest();

        System.out.println(s.getBalance());
        s.applyMonthlyFee();
        System.out.println(s.getBalance());



        StudentSavingsAccount st = new StudentSavingsAccount(khaled, 500, 7777, 5.0);
        System.out.println(st);

        st.deposit(100);

        st.addInterest();
        System.out.println(st.getBalance());
        st.applyMonthlyFee();

        System.out.println(st.getBalance());


    }
}



