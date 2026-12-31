public class Main {
    public static void main(String[] args) {

        Card c = new Card("4400123456789012", 1234);
        c.block(1234);
        System.out.println(c.isBlocked());
        c.unblock(1234);
        System.out.println(c.isBlocked());



        Customer k = new Customer("Khaled", "+77001112233");
        System.out.println(k);
        k.setPhone("+77009998877");
        System.out.println(k);

    }
}



