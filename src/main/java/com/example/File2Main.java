package com.example;

import java.time.LocalTime;
import java.io.PrintStream;

public class File2Main {
    public static void main(String[] args) {
        printSampleTextAndTime();
    }

    public static void printSampleTextAndTime() {
        SampleTextPrinter sampleTextPrinter = new SampleTextPrinter();
        sampleTextPrinter.printSampleText();
        TimePrinter timePrinter = new TimePrinter();
        timePrinter.printTime();
        System.out.println("Hello from file 2");
    }
}

class SampleTextPrinter {
    public void printSampleText() {
        System.out.println("Sample text");
    }
}

class TimePrinter {
    public void printTime() {
        LocalTime localTime = LocalTime.now();
        System.out.println(localTime);
    }
}