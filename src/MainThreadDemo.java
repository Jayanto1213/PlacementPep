public class MainThreadDemo {
    public static void main(String[] args) {
        Thread t =Thread.currentThread();
        System.out.println("current thread: "+t.getName());
        System.out.println("Thread Id: "+t.threadId());
    }
}
