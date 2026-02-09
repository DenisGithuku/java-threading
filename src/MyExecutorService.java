import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class MyExecutorService {
    private final Counter counter;
    private final ExecutorService executor;

    public MyExecutorService(Counter counter) {
        this.counter = counter;
        this.executor = Executors.newFixedThreadPool(2);
    }

    public void firstRunner() {
        executor.submit(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
    }

    public void secondRunner() {
        executor.submit(() -> {
            for (int i = 0; i < 1000; i++) {
                counter.increment();
            }
        });
    }

    public void shutdown() {
        this.executor.shutdown();
    }

    public void await() {
        try {
            this.executor.awaitTermination(5, TimeUnit.SECONDS);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
