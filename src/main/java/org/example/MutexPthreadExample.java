package org.example;

public class MutexPthreadExample {
    public static void main(String[] args) {
        System.out.println("=== Mutex and Thread Synchronization Example ===\n");

        // Create shared data object
        SharedData sharedData = new SharedData();

        // Messages to be written
        String[] messages = {
                "Hello from Thread 1",
                "Java Threading Example",
                "Mutex Synchronization",
                "Producer-Consumer Pattern",
                "End of Messages"
        };

        // Create writer and reader threads
        WriterThread writer = new WriterThread(sharedData, messages);
        ReaderThread reader = new ReaderThread(sharedData, messages.length);

        // Start both threads
        writer.start();
        reader.start();

        // Wait for both threads to complete
        try {
            writer.join();
            reader.join();
        } catch (InterruptedException e) {
            e.printStackTrace();
        }

        System.out.println("\n=== All threads completed successfully ===");
    }
}