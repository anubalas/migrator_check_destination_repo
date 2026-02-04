package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class CurrentTimePrinter {
    public String printCurrentTime() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        System.out.println(formattedTime);
        return "Current time printed";
    }

    public static void main(String[] args) {
        CurrentTimePrinter currentTimePrinter = new CurrentTimePrinter();
        currentTimePrinter.printCurrentTime();
    }
}