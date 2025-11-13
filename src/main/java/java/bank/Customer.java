package java.bank;

public class Customer {
    private int nif;
    private String name;
    private String surname;

    public Customer(int nif, String name, String surname) {
        this.nif = nif;
        this.name = name;
        this.surname = surname;
    }

    public int getNif() {
        return nif;
    }

    public void setNif(int nif) {
        this.nif = nif;
    }

    public String getSurname() {
        return surname;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return "customer{" +
                "nif=" + nif +
                ", name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                '}';
    }
}
