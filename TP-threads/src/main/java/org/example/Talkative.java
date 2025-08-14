package org.example;


class Talkative implements Runnable {
    private int number;

    public Talkative(int number) {
        this.number = number;
    }


    public void run() {
        for (int i = 0; i < 10; i++) {
            System.out.println(number);
        }

    }
    public static void main(String[] args) {
        Thread[] threads = new Thread[10];

        // Création des threads
        for (int i = 0; i < 10; i++) {
            Talkative talkative = new Talkative((i + 1) * 10);
            threads[i] = new Thread(talkative);
            threads[i].start();
        }

    }
}
