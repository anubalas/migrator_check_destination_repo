package com.example;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TimePrinter {
    public String printTime() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        System.out.println(formattedTime);
        return "Time printed successfully";
    }
}