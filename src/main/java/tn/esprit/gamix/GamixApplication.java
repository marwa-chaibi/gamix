package tn.esprit.gamix;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class GamixApplication {

    public static void main(String[] args) {
        SpringApplication.run(GamixApplication.class, args);
    }

}
