public class SimpleAccount extends Account {

    @Override
    boolean add(long amount) {
        balance += amount;
        return true;
    }

    @Override
    boolean pay(long amount) {
        if (amount <= balance) {
            balance -= amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean transfer(Account account, long amount) {
        if (amount <= Math.abs(account.balance) && amount <= balance) {
            pay(amount);
            account.add(amount);
            return true;
        } else {
            return false;
        }
    }
}
