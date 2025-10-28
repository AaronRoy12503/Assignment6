package org.example;

class ReaderThread extends Thread {
    private final SharedData sharedData;
    private final int messagesToRead;

    public ReaderThread(SharedData sharedData, int messagesToRead) {
        this.sharedData = sharedData;
        this.messagesToRead = messagesToRead;
    }

    @Override
    public void run() {
        for (int i = 0; i < messagesToRead; i++) {
            sharedData.readData();
            try {
                Thread.sleep(700);  // Simulate some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
