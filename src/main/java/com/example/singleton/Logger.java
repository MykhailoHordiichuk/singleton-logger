package com.example.singleton;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Logger {

    private static Logger instance;
    private final List<String> entries = new ArrayList<>();

    private Logger() {
    }

    public static Logger getInstance() {
        if (instance == null) {
            instance = new Logger();
        }
        return instance;
    }

    public void log(String message) {
        String entry = LocalDateTime.now() + " | " + message;
        entries.add(entry);
        System.out.println(entry);
    }

    public List<String> getEntries() {
        return Collections.unmodifiableList(entries);
    }
}