package com.example.java_service_ss19_b1;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import java.util.concurrent.TimeUnit;

@SpringBootApplication
public class JavaServiceSs19B1Application {
    public static void main(String[] args) {
        long expiration = TimeUnit.MINUTES.toMillis(15);

        System.out.println("token config");
        System.out.println("Expiration (ms): " + expiration);
        System.out.println("Expiration (seconds): " + expiration / 1000);
        System.out.println("Expiration (minutes): " + expiration / 1000 / 60);

        SpringApplication.run(JavaServiceSs19B1Application.class, args);
    }
}