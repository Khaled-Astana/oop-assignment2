public class Customer {


    private String name;
    private String phone;


    public Customer (String name , String phone){

        if (name == null || name.isBlank()){
            throw new IllegalArgumentException("Name cannot be empty");

        }
        this.name = name;
        setPhone(phone);
    }

    public void setPhone(String phone) {
        if (phone == null || phone.isBlank()) {
            throw new IllegalArgumentException("Phone cannot be empty");
        }
        this.phone = phone;
    }

    public String getName() {
        return name;
    }
    public String getPhone() {
        return phone;
    }
    @Override
    public String toString() {
        return name + " (" + phone + ")";
    }
}
