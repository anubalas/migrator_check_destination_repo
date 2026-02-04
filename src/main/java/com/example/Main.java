package com.example;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class Main {
    public static void main(String[] args) {
        TimePrinter timePrinter = new TimePrinter();
        timePrinter.printTime();
    }
}

class TimePrinter {
    public void printTime() {
        LocalTime localTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedTime = localTime.format(formatter);
        System.out.println(formattedTime);
    }
}