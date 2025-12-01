public class SimpleAccount extends Account{

    @Override
    public boolean add(long amount) {
        long currentBalance = getBalance();
        long sum = currentBalance + amount;
        setBalance(sum);
        return sum > currentBalance;
    }

    @Override
    public boolean pay(long amount) {
        long currentBalance = getBalance();
        if(currentBalance >= amount) {
            setBalance(currentBalance - amount);
            return true;
        } else {
            return false;
        }
    }
}
