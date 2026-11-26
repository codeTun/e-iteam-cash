package tn.iteam.models;


import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Customer {
    private Long customerId; // may be null if MS-CUSTOMER DTO doesn’t expose it
    private String firstName;
    private String lastName;
    private String email;
    private String mobileNumber;
    private String environment;
}
