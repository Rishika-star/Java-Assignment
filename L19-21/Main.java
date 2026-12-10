
import java.util.LinkedList;
import java.util.Queue;

class Buffer {

    private Queue<Integer> queue = new LinkedList<>();
    private final int capacity = 3;

    // Producer method
    public synchronized void produce(int item)
            throws InterruptedException {

        while (queue.size() == capacity) {
            System.out.println("Buffer is FULL. Producer waiting...");
            wait();
        }

        queue.add(item);

        System.out.println("Produced: " + item);
        System.out.println("Buffer: " + queue);

        notifyAll();
    }

    // Consumer method
    public synchronized void consume()
            throws InterruptedException {

        while (queue.isEmpty()) {
            System.out.println("Buffer is EMPTY. Consumer waiting...");
            wait();
        }

        int item = queue.remove();

        System.out.println("Consumed: " + item);
        System.out.println("Buffer: " + queue);

        notifyAll();
    }
}

class Producer extends Thread {

    private Buffer buffer;

    Producer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.produce(i);
                Thread.sleep(500);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

class Consumer extends Thread {

    private Buffer buffer;

    Consumer(Buffer buffer) {
        this.buffer = buffer;
    }

    public void run() {
        try {
            for (int i = 1; i <= 5; i++) {
                buffer.consume();
                Thread.sleep(1000);
            }
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}

public class Main {

    public static void main(String[] args) {

        Buffer buffer = new Buffer();

        Producer producer = new Producer(buffer);
        Consumer consumer = new Consumer(buffer);

        producer.setName("Producer");
        consumer.setName("Consumer");

        producer.start();
        consumer.start();
    }
}
