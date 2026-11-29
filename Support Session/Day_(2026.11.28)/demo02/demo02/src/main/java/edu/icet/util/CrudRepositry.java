package edu.icet.util;

import java.util.List;

public interface CrudRepositry <T, I extends Number>{
    List<T> getAll();
    T getAllById(T id);
    void save(T t);
    void update(T t);
}
