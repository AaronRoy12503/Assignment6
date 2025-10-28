package org.example;

import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import java.util.concurrent.locks.Condition;

class SharedData {
    private String message;
    private boolean available = false;
    private final Lock mutex = new ReentrantLock();
    private final Condition condition = mutex.newCondition();

    // Writer method - Thread_1 writes data
    public void writeData(String data) {
        mutex.lock();  // Acquire mutex lock
        try {
            while (available) {
                // Wait if data hasn't been read yet
                condition.await();
            }

            this.message = data;
            this.available = true;
            System.out.println("WRITER: Written data: " + data);

            condition.signalAll();  // Notify waiting reader
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            mutex.unlock();  // Release mutex lock
        }
    }

    // Reader method - Thread_2 reads data
    public String readData() {
        mutex.lock();  // Acquire mutex lock
        String data = null;
        try {
            while (!available) {
                // Wait if no data available to read
                condition.await();
            }

            data = this.message;
            this.available = false;
            System.out.println("READER: Read data: " + data);

            condition.signalAll();  // Notify waiting writer
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        } finally {
            mutex.unlock();  // Release mutex lock
        }
        return data;
    }
}
