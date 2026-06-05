package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Random;

@SpringBootApplication
@RestController
public class DemoApplication {

    private final String color;
    private final String servername;

    public DemoApplication() {
        this.color = getRandomColor();
        String name;
        try {
            name = InetAddress.getLocalHost().getHostName();
        } catch (UnknownHostException e) {
            name = "Unknown-Host";
        }
        this.servername = name;
    }

    private String getRandomColor() {
        String letters = "0123456789ABCDEF";
        StringBuilder colorBuilder = new StringBuilder("#");
        Random random = new Random();
        for (int i = 0; i < 6; i++) {
            colorBuilder.append(letters.charAt(random.nextInt(16)));
        }
        return colorBuilder.toString();
    }

    @GetMapping("/")
    public String home() {
        return String.format("<h1 style=\"color:%s;\">Responding Server: %s </h1>", color, servername);
    }

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }
}
