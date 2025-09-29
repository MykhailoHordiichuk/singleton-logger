package com.example.singleton;

public class Main {
    public static void main(String[] args) {
        new ServiceA().doWork();
        new ServiceB().doWork();
        new ServiceC().doWork();

        Logger l1 = Logger.getInstance();
        Logger l2 = Logger.getInstance();
        System.out.println("Same instance: " + (l1 == l2));

        System.out.println("Total log entries: " + l1.getEntries().size());
    }
}