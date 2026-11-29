package edu.icet.service.impl;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import edu.icet.repository.CustomerRepository;
import edu.icet.service.CustomerService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

    final CustomerRepository repository;
    @Override
    public boolean addCustomer(CustomerDto customerDto) {
        repository.save(new ModelMapper().map(customerDto, CustomerEntity.class));
        return true;
    }

    @Override
    public List<CustomerDto> getAll() {
        List<CustomerEntity> all = repository.findAll();
        ArrayList<CustomerDto> customerDtoArrayList = new ArrayList<>();
        all.forEach(customerEntity -> customerDtoArrayList.add(new ModelMapper().map(customerEntity,CustomerDto.class)));
        return customerDtoArrayList;
    }

    @Override
    public CustomerDto searchById(Integer id) {
        return new ModelMapper().map(repository.findById(id),CustomerDto.class);
    }

    @Override
    public boolean deleteById(Integer id) {
        repository.deleteById(id);
        return true;
    }

    @Override
    public boolean updateCustomer(CustomerDto customerDto) {
        repository.save(new ModelMapper().map(customerDto,CustomerEntity.class));
        return true;
    }
}
