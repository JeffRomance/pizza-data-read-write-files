public class Customer {
    private String name;
    private String phone;
    private String email;

    public Customer(String name, String phone, String email){
        this.name = name;
        this.phone = phone;
        this.email = email;
    }

    public String getName(){
        return this.name;
    }

    public String getPhone(){
        return this.phone;
    }

    public String getEmail(){
        return this.email;
    }

    @Override
    public String toString(){
        return String.format("%s;%s;%s", name, phone, email);
    }
}
