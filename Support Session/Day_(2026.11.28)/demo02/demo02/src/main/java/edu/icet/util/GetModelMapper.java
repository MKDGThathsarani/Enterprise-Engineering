package edu.icet.util;

import org.modelmapper.ModelMapper;

public class GetModelMapper {

    private static GetModelMapper instance;

    private ModelMapper modelMapper;
    private GetModelMapper(){
        this.modelMapper=new ModelMapper();
    }
    public ModelMapper getModelMapper(){
        return modelMapper;
    }
    public static GetModelMapper getInstance() {
//        if (instance == null){
//           return  instance = new GetModelMapper();
//        }
//        return instance;

        return instance==null?instance = new GetModelMapper():instance;


    }
}
