public class BankAccount {
    
    private long balance ;

    public synchronized void deposit(long amount){
        if (amount >= 0) {
            balance += amount;
        }
    }

    public synchronized void withdraw(long amount){
        if (amount >= 0) {
            balance -= amount;
        }
    }

    public long getBalance(){
        return this.balance ;
    }
}
