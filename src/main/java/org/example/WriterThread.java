package org.example;

class WriterThread extends Thread {
    private SharedData sharedData;
    private String[] messages;

    public WriterThread(SharedData sharedData, String[] messages) {
        this.sharedData = sharedData;
        this.messages = messages;
    }

    @Override
    public void run() {
        for (String message : messages) {
            sharedData.writeData(message);
            try {
                Thread.sleep(500);  // Simulate some work
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}
