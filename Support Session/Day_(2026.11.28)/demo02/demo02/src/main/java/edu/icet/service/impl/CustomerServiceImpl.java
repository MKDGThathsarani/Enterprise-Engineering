package edu.icet.service.impl;

import edu.icet.dto.CustomerDto;
import edu.icet.entity.CustomerEntity;
import edu.icet.repository.CustomerRepository;
import edu.icet.service.CustomerService;
import edu.icet.util.GetModelMapper;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
@Service
@RequiredArgsConstructor
public class CustomerServiceImpl implements CustomerService {

   final CustomerRepository repository;
   final ModelMapper modelMapper;
    @Override
    public List<CustomerDto> getAll() {

//        ModelMapper modelMapper = GetModelMapper.getInstance().getModelMapper();

        List<CustomerEntity> all = repository.findAll();
        ArrayList<CustomerDto> customerDtoArrayList = new ArrayList<>();
        all.forEach(customerEntity -> {
            customerDtoArrayList.add(
             modelMapper.map(customerEntity,CustomerDto.class)
            );
        });

        return customerDtoArrayList;

    }
}
