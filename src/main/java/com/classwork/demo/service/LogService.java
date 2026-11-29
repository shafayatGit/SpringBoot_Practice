package com.classwork.demo.service;

import org.springframework.stereotype.Service;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Service
public class LogService {

    private static final String LOG_FILE = "activity.log";

    // Plain text file I/O: append=true means we don't overwrite past logs
    public void log(String message) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(LOG_FILE, true))) {
            writer.println(LocalDateTime.now() + " - " + message);
        } catch (IOException e) {
            System.out.println("Could not write log: " + e.getMessage());
        }
    }

    public List<String> viewLog() {
        List<String> logs = new ArrayList<>();

        File file = new File(LOG_FILE);
        if (!file.exists()) {
            return logs;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                logs.add(line);
            }
        } catch (IOException e) {
            System.out.println("Could not read log: " + e.getMessage());
        }

        return logs;
    }

}