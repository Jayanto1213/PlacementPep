public class BankDeadLock {
    static final Object account1 =new Object();
    static final Object account2 =new Object();

    public static void main(String[] args) {
        Thread t1 =new Thread(()->{
            synchronized (account1){
                System.out.println("Customer A locked account 1");
                synchronized (account2){
                    System.out.println("Customer A locked account 2");
                }
            }
        });

        Thread t2=new Thread(()->{
            synchronized (account1){
                System.out.println("Customer B locked account 1");
                synchronized (account2){
                    System.out.println("Customer B locked account 2");
                }
            }
        });

        t1.start();
        t2.start();
    }
}
