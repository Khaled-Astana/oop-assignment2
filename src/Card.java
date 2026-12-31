public class Card {

    private String cardNumber;
    private int pin;
    private boolean blocked;


    public Card(String cardNumber, int pin) {
       if(cardNumber == null || cardNumber.length()!=16){
        throw new IllegalArgumentException("Card must be 16 digits");
       }
       if (pin < 1000 || pin > 9999){
           throw new IllegalArgumentException("PIN must be 4 digits");
       }
        this.cardNumber = cardNumber;
        this.pin = pin;
        this.blocked = false;
    }

    public String getMaskedNumber() {
        return "**** **** **** " + cardNumber.substring(12);
    }

    @Override
    public String toString() {
        return "Card[" + getMaskedNumber() + ", blocked=" + blocked + "]";
    }


    public boolean checkPin(int enterPin) {
        if (blocked) {
            return false;
        }
        return pin == enterPin;
    }

    public void block(int enterPin) {
        if (enterPin != this.pin) {
            throw new IllegalArgumentException("Wrong PIN");
        }
        blocked = true;
    }
    public void unblock(int enterPin) {
        if (enterPin != this.pin) {
            throw new IllegalArgumentException("Wrong PIN card stays blocked");
        }
        else{
        blocked = false;
        }
    }

    public boolean isBlocked() {
        return blocked;
    }

}