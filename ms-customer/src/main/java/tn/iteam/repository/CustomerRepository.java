package tn.iteam.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import tn.iteam.entities.Customers;

import java.util.Optional;

public interface CustomerRepository extends JpaRepository<Customers, Long> {
    // select * from customer
    Optional<Customers> findByMobileNumber (String mobileNumber);
}
