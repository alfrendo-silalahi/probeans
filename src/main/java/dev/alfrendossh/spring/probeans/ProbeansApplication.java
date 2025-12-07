package dev.alfrendossh.spring.probeans;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ProbeansApplication implements CommandLineRunner {
    private final MessageService messageService;

    public ProbeansApplication(MessageService messageService) {
        this.messageService = messageService;
    }

    public static void main(String[] args) {
        SpringApplication.run(ProbeansApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println(messageService.getMessage());
    }
}
