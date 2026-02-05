package com.file1main;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.PrintStream;

public class File1Main {
    public static void main(String[] args) {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        System.out.println("Current Time: " + formattedTime);
        System.out.println("Hello from file 1");
    }
}