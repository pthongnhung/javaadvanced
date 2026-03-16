package lession1;

public class Customer {
    private String cusName;
    private String email;
    private String Adress;

    public Customer(String cusName, String email, String adress) {
        this.cusName = cusName;
        this.email = email;
        Adress = adress;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCusName() {
        return cusName;
    }

    public void setCusName(String cusName) {
        this.cusName = cusName;
    }

    public String getAdress() {
        return Adress;
    }

    public void setAdress(String adress) {
        Adress = adress;
    }
}
