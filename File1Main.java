package com.file1;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class File1Main {
    public static void main(String[] args) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        LocalDateTime currentTime = LocalDateTime.now();
        String formattedTime = currentTime.format(formatter);
        System.out.println(formattedTime);
        System.out.println("Hello from file 1");
    }
}