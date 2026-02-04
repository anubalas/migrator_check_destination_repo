package com.timeprinter;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.io.PrintStream;

public class TimePrinter {
    public String printTime() {
        LocalDateTime currentTime = LocalDateTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        PrintStream out = System.out;
        out.println(formattedTime);
        return "Hello from file 1";
    }
}