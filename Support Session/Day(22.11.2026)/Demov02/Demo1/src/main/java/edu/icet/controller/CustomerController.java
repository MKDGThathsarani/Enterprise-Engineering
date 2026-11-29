package edu.icet.controller;

import edu.icet.dto.CustomerDto;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@CrossOrigin
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService service;
    @PostMapping("/add")
    public boolean addCustomer(@RequestBody CustomerDto customer) {
        return service.addCustomer(customer);

    }
    @GetMapping("/get-all")
    public List<CustomerDto> getAll(){
        return service.getAll();
    }
//    http://localhost:8080/customer/search-by-id/2
    @GetMapping("/search-by-id/{id}")
    public CustomerDto searchById(@PathVariable Integer id){
        return service.searchById(id);
    }
    @DeleteMapping("/delete-by-id/{id}")
    public boolean deleteById(@PathVariable Integer id){
        return service.deleteById(id);
    }

    @PatchMapping("/update")
    public boolean updateCustomer(@RequestBody CustomerDto customerDto){
        return service.updateCustomer(customerDto);
    }
}
