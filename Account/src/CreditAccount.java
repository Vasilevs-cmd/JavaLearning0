public class CreditAccount extends Account {

    public long limit;

    public CreditAccount(long limit) {
        this.limit = limit;
    }

    @Override
    boolean add(long amount) {
        if (amount <= Math.abs(balance)) {
            balance += amount;
            return true;
        } else {
            return false;
        }
    }

    @Override
    boolean pay(long amount) {
        long balanceTmp = balance;
        balanceTmp -= amount;

        if (balanceTmp >= limit) {
            balance = balanceTmp;
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean transfer(Account account, long amount) {
        long balanceTmp = balance;
        balanceTmp -= amount;

        if (balanceTmp >= limit) {
            pay(amount);
            account.add(amount);
            return true;
        } else {
            return false;
        }
    }
}