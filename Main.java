public class Main {
    static void main(String[] args) {
        Account account1 = new SimpleAccount();
        Account account2 = new CreditAccount(-1000);

        account1.balance = 100;

        account2.balance = -100;


        System.out.println("account1 (обычный): " + account1.getBalance());
        System.out.println("account2 (кредитный): " + account2.getBalance());
        System.out.println();

        account1.transfer(account2, 50);
//        account1.transfer(account2, 50);
//
//        account2.transfer(account1, 50);
//        account2.transfer(account1, 50);

        System.out.println("account1 (обычный): " + account1.getBalance());
        System.out.println("account2 (кредитный): " + account2.getBalance());
    }
}