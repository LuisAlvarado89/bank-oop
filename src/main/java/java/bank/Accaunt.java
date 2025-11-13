package java.bank;

public class Accaunt {
    private String iban;
    private double balance;
    private Customer customer;

    public Accaunt(String iban, double balance, Customer customer) {
        this.iban = iban;
        this.balance = balance;
        this.customer = customer;
    }

    public String getIban() {
        return iban;
    }

    public void setIban(String iban) {
        this.iban = iban;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public String toString() {
        return "Accaunt{" +
                "iban='" + iban + '\'' +
                ", balance=" + balance +
                ", customer=" + customer +
                '}';
    }
}
