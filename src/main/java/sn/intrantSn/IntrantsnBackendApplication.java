package sn.intrantSn;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class IntrantsnBackendApplication {

    public static void main(String[] args) {
        SpringApplication.run(IntrantsnBackendApplication.class, args);
    }

}
