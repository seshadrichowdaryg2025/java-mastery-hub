package com.kafka;

import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class KafkaPlayGroundLauncher {
    public static void main(String[] args) {

        System.out.println("Hello and welcome!");

        for (int i = 16; i <= 20; i++) {
            System.out.println("i = " + i);
        }
    }
}