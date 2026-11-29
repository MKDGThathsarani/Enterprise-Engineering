package edu.icet.util;

import edu.icet.dto.CustomerDto;

import java.util.List;

public class UsageCrudRepo implements CrudRepositry<CustomerDto,Integer>{

    @Override
    public List<CustomerDto> getAll() {
        return List.of();
    }

    @Override
    public CustomerDto getAllById(CustomerDto id) {
        return null;
    }

    @Override
    public void save(CustomerDto customerDto) {

    }

    @Override
    public void update(CustomerDto customerDto) {

    }
}
