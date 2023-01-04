package co.egen.somch.lis;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients("co.egen.somch.lis")
@EnableDiscoveryClient
public class LaboratoryServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(LaboratoryServiceApplication.class, args);
    }

}
