package com.manideep.ecommerce;

import io.github.cdimascio.dotenv.Dotenv;
import io.github.cdimascio.dotenv.DotenvEntry;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class EcommerceApplication {

  public static void main(String[] args) {
    Dotenv dotenv = Dotenv.configure().load();
    System.out.println(dotenv.get("PORT"));
    dotenv
      .entries()
      .forEach((DotenvEntry entry) -> {
        System.setProperty(entry.getKey(), entry.getValue());
      });

    SpringApplication.run(EcommerceApplication.class, args);
  }
}
