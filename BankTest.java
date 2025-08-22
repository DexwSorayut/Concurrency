import java.util.ArrayList;

public class BankTest {
    public static void main(String[] args) {

        BankAccount a = new BankAccount() ;
        ArrayList<Thread> t = new ArrayList<>() ;
        int numDepositor = 2 ;
        int numWithdrawer = 0 ;
        int value = 100 ;
        int round = 10000 ;

        // Depositor
        for (int i = 0; i < numDepositor; i++) {
            Thread t1 = new Thread(new Depositor(a, value, round)) ;
            t.add(t1) ;
        }

        //Withdrawer
        for (int i = 0; i < numWithdrawer; i++) {
            Thread t1 = new Thread(new Withdrawer(a, value, round)) ;
            t.add(t1) ;
        }

        //Start
        for (Thread thread : t) {
            thread.start() ; 
        }
        try {
            for (Thread thread : t) {
            thread.join() ; 
        }
        } catch (Exception e) {
            System.out.println(e);
        }

        System.out.println("Exception value : " + ((numDepositor-numWithdrawer)*value*round)) ;

        System.out.println("Real value : " + a.getBalance()) ;
    }
    
}
