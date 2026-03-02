package quiz5;

public class StringBuilderTest {
    public static void main(String[] args) throws InterruptedException {
        StringBuilder sb = new StringBuilder("Start");
 
        Runnable task = () -> {
            for (int i = 0; i < 1000; i++) {
                sb.append("X");
            }
        };
 
        Thread t1 = new Thread(task);
        Thread t2 = new Thread(task);
 
        t1.start();
        t2.start();
        t1.join();
        t2.join();
 
        System.out.println("Final length (StringBuilder): " + sb.length());
    }
}