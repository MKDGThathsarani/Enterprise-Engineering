package edu.icet.controller;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/customer")
@RequiredArgsConstructor
public class CustomerController {

    final CustomerService customerService;


    @GetMapping("/all")
    public ResponseEntity<List<CustomerDto>> getCustomers(){
        return ResponseEntity.ok(customerService.getAll());
    }

    @GetMapping("/search/by-name")
    public ResponseEntity<List<CustomerDto>> getByName(@RequestParam String name){
        return ResponseEntity.ok(customerService.findByName(name));
    }

    @GetMapping("/search/by-address")
    public ResponseEntity<List<CustomerEntity>> getByAddress(@RequestParam String address){
        return ResponseEntity.ok(customerService.findByAddress(address));
    }

}