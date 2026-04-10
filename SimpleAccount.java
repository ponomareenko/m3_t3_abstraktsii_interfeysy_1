public class SimpleAccount extends Account {
    @Override
    public boolean transfer(Account account, long amount) {
        if (amount != 0 && account.balance > 0 && account.balance >= amount) {
            account.pay(amount);
            add(amount);
            System.out.println("Транз. обычная на " + amount + " прошла");
            return true;
        } else {
            System.out.println("Транз. обычная на " + amount + " не прошла");
            return false;
        }
    }
}
