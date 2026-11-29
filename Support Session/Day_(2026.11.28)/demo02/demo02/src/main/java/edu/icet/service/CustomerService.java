package edu.icet.service;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface CustomerService {
    List<CustomerEntity> findByName(String name);
    List<CustomerEntity> findByAddress(String address);

    @Nullable List<CustomerDto> getAll();
}
