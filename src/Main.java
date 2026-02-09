void main() throws Exception {
    Counter counter = new Counter();
    System.out.println(counter.getCount());

    // Creating threads manually
//    Thread myFirstThread = new Thread(() -> {
//        for (int i = 0; i < 1000; i++) {
//            counter.increment();
//        }
//    });
//
//    Thread mySecondThread = new Thread(() -> {
//        for (int i = 0; i < 1000; i++) {
//            counter.increment();
//        }
//    });
//
//    myFirstThread.start();
//    mySecondThread.start();
//
//    myFirstThread.join();
//    mySecondThread.join();
//
//    System.out.println(counter.getCount());

    MyExecutorService executorService = new MyExecutorService(counter);
    executorService.firstRunner();
    executorService.secondRunner();
    executorService.shutdown();
    executorService.await();
    System.out.println(counter.getCount());
}