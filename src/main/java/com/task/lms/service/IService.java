package com.task.lms.service;

import java.util.List;
import java.util.UUID;

public interface IService <T>{
    T save(T t);
    T findById(UUID id);
    List<T> findAll();
    void deleteById(UUID id);
}
