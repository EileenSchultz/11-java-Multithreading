import java.util.concurrent.atomic.AtomicInteger;

public class Lucky {
    static final AtomicInteger x = new AtomicInteger(0);
    static final AtomicInteger count = new AtomicInteger(0);

    static boolean isLucky(int n) {
        return (n % 10) + (n / 10) % 10 + (n / 100) % 10
                == (n / 1000) % 10 + (n / 10000) % 10 + (n / 100000) % 10;
    }

    static class LuckyThread extends Thread {
        @Override
        public void run() {
            while (true) {
                int n = x.incrementAndGet();
                if (n > 999999) {
                    break;
                }
                if (isLucky(n)) {
                    System.out.println(n);
                    count.incrementAndGet();
                }
            }
        }
    }

    public static void main(String[] args) throws InterruptedException {
        Thread t1 = new LuckyThread();
        Thread t2 = new LuckyThread();
        Thread t3 = new LuckyThread();
        t1.start();
        t2.start();
        t3.start();
        t1.join();
        t2.join();
        t3.join();
        System.out.println("Total: " + count.get());
    }
}