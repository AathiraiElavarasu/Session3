package quiz5;
public class StringBufferTest {
    public static void main(String[] args) throws InterruptedException {
        StringBuffer sbf = new StringBuffer("Start");
 
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                sbf.append("X");
            }
        };
 
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
 
        t1.start();
        t2.start();
        t1.join();
        t2.join();
 
        System.out.println("Final length (StringBuffer): " + sbf.length());
    }
}
