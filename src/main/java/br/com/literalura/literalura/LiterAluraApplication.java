package br.com.literalura.literalura;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class LiterAluraApplication implements CommandLineRunner {

    public static void main(String[] args) {
        SpringApplication.run(LiterAluraApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("O Spring Boot iniciou e o LiterAlura está pronto!");
        // É aqui que chamaremos a nossa classe Principal que terá o Menu (while).
    }
}