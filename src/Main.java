public class Main {
    public static void main(String[] args) {

        CheckingAccount c1 = new CheckingAccount();
        c1.account = "C001";
        c1.balance = 1000;
        c1.limit = 500;

        SavingsAccount s1 = new SavingsAccount();
        s1.account = "S001";
        s1.balance = 2000;

        COD cod1 = new COD();
        cod1.account = "COD001";
        cod1.balance = 5000;


    }
}