public abstract class Account {
    protected long balance;
    protected long amount;

    public boolean add(long amount) {
        if (amount != 0) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    public boolean pay(long amount) {
        if (amount != 0) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

    public abstract boolean transfer(Account account, long amount);

    public long getBalance() {
        return balance;
    }
}
