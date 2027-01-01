package be.kdg.yugioh;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;
import org.springframework.scheduling.annotation.EnableAsync;

@SpringBootApplication
@EnableAsync
@EnableCaching
public class YugiohApp {
    public static void main(final String[] args) {
        SpringApplication.run(YugiohApp.class, args);
    }
}
