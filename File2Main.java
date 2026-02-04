package com.file2;

import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class File2Main {
    public static String getSampleText() {
        return "Hello from file 2";
    }

    public static void main(String[] args) {
        String sampleText = getSampleText();
        System.out.println(sampleText);
        LocalTime currentTime = LocalTime.now();
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        String formattedTime = currentTime.format(formatter);
        System.out.println(formattedTime);
    }
}