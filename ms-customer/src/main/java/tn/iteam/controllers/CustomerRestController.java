package tn.iteam.controllers;


import jakarta.ws.rs.PathParam;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.*;
import tn.iteam.config.CustomerContactInfo;
import tn.iteam.dto.CustomerDto;
import tn.iteam.entities.Customers;
import tn.iteam.services.CustomerService;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class CustomerRestController {
    // Faire appel a la couche service
    private final CustomerService customerService;
    @Autowired
    private Environment environment;

    @Autowired
    private CustomerContactInfo customerContactInfo;


    @GetMapping("/customers")
    public List<Customers> getAllCustomers() {
        return customerService.getAllCustomers();
    }

    @GetMapping("/customers/{id}")
    public CustomerDto getCustomerById(@PathVariable(name="id") Long id) {
        CustomerDto customer = customerService.getCustomerById(id);
        String port = environment.getProperty("server.port");
        customer.setEnvironment(port);
        return customer;
    }


    @GetMapping("/customers/fetch")
    public CustomerDto getCustmerByMobile(@PathParam(value="mobileNumber") String mobileNumber) {

        return customerService.getCustmerByMobile(mobileNumber);
    }


    @PostMapping("/customers")
    public void saveCustomer(@RequestBody CustomerDto customerDto) {
        customerService.saveCustomer(customerDto);

    }

    //creer un variable locale et injecter directement la valeur de .yaml
    @Value("${build.version}")
    private String buildVersion;

    @GetMapping("/build-version")
    public String getBuildVersion(){
        return buildVersion;
    }

    @GetMapping("/app-message")
    public String getAppMessage(){
        return environment.getProperty("APP_MESSAGE");
    }

    @GetMapping("/contact-info")
    public CustomerContactInfo getContactInfo(){
        return customerContactInfo;
    }



}
