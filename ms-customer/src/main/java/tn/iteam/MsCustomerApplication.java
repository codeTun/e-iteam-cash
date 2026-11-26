package tn.iteam;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import tn.iteam.config.CustomerContactInfo;
import tn.iteam.entities.Customers;
import tn.iteam.entities.Customers;
import tn.iteam.repository.CustomerRepository;

import java.util.List;

@SpringBootApplication
@EnableConfigurationProperties(CustomerContactInfo.class)
public class MsCustomerApplication {

    public static void main(String[] args) {
        SpringApplication.run(MsCustomerApplication.class, args);
        System.out.println("########### Ms Customer Application Started ###########");
    }

    @Bean
    public CommandLineRunner commandLineRunner(CustomerRepository customerRepository) {
        return args -> {
            List<Customers> customer = List.of(
                    Customers.builder()
                            .firstName("Iheb")
                            .lastName("Elazheri")
                            .email("iheb@gmail.com")
                            .mobileNumber("12345678")
                            .build(),
                    Customers.builder()
                            .firstName("Dhia")
                            .lastName("Gaied")
                            .email("Dhia@gmail.com")
                            .mobileNumber("837893719")
                            .build()
            );
            customerRepository.saveAll(customer);
        };
    }

}
