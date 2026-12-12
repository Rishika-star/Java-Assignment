import java.util.LinkedList;

class Buffer {
    private LinkedList<Integer> items = new LinkedList<>();
    private int capacity = 3;

    synchronized void produce(int value) throws InterruptedException {
        while (items.size() == capacity) {
            System.out.println("Buffer full. Producer waiting.");
            wait();
        }

        items.add(value);
        System.out.println("Produced: " + value + " | Buffer: " + items);
        notifyAll();
    }

    synchronized int consume() throws InterruptedException {
        while (items.isEmpty()) {
            System.out.println("Buffer empty. Consumer waiting.");
            wait();
        }

        int value = items.removeFirst();
        System.out.println("Consumed: " + value + " | Buffer: " + items);
        notifyAll();

        return value;
    }
}

public class ProducerConsumerDemo {
    public static void main(String[] args) {
        Buffer buffer = new Buffer();

        Thread producer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.produce(i);
                    Thread.sleep(500);
                }
            } catch (InterruptedException e) {
                System.out.println("Producer interrupted.");
            }
        });

        Thread consumer = new Thread(() -> {
            try {
                for (int i = 1; i <= 5; i++) {
                    buffer.consume();
                    Thread.sleep(800);
                }
            } catch (InterruptedException e) {
                System.out.println("Consumer interrupted.");
            }
        });

        producer.start();
        consumer.start();
    }
}