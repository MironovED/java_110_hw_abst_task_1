public class CreditAccount extends Account {
    private long creditLimit; //кредитный лимит
    final private long UPPER_LIMIT = 0; //верхний порог, выше которого нельзя пополнить

    public CreditAccount(long creditLimit) {
        this.creditLimit = Math.negateExact(creditLimit);
    }

    @Override
    public boolean add(long amount) {
        long currentBalance = getBalance();
        long sum = currentBalance + amount;
        if (sum <= UPPER_LIMIT) {
            setBalance(sum);
            return true;
        } else {
            return false;
        }
    }

    @Override
    public boolean pay(long amount) {
        long currentBalance = getBalance();
        long sum = currentBalance - amount;
        if (creditLimit <= sum) {
            setBalance(sum);
            return true;
        } else {
            return false;
        }
    }
}
