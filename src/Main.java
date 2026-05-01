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

        System.out.println(c1.account + " " + c1.balance + " " + c1.limit);
        System.out.println(s1.account + " " + s1.balance);
        System.out.println(cod1.account + " " + cod1.balance);
    }
}