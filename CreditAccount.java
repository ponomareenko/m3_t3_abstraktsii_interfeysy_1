public class CreditAccount extends Account {
    private long creditLimit;

    public CreditAccount(long creditLimit) {
        this.creditLimit = creditLimit;
    }

    @Override
    public boolean transfer(Account account, long amount) {
        if (amount != 0 && account.balance > creditLimit && (balance + amount) < 0) {
            account.pay(amount);
            add(amount);
            System.out.println("Транз. кредитная на " + amount + " прошла");
            return true;
        } else {
            System.out.println("Транз. кредитная на " + amount + " не прошла");
            return false;
        }
    }
}