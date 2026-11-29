package edu.icet.service;

import edu.icet.dto.CustomerDto;

import java.util.List;

public interface CustomerService {
    boolean addCustomer(CustomerDto customerDto);
    List<CustomerDto> getAll();
    CustomerDto searchById(Integer id);
    boolean deleteById(Integer id);

    boolean updateCustomer(CustomerDto customerDto);
}
