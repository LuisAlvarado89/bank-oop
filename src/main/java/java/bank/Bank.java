package java.bank;

public class Bank {
    private String nameBank;
    public String accaunt;

    public Bank(String nameBank, String accaunt) {
        this.nameBank = nameBank;
        this.accaunt = accaunt;

    }

    public String getNameBank() {
        return nameBank;
    }

    public void setNameBank(String nameBank) {
        this.nameBank = nameBank;
    }

    public String getAccaunt() {
        return accaunt;
    }

    public void setAccaunt(String accaunt) {
        this.accaunt = accaunt;
    }

    @Override
    public String toString() {
        return "bank{" +
                "nameBank='" + nameBank + '\'' +
                ", accaunt='" + accaunt + '\'' +
                '}';
    }
}
