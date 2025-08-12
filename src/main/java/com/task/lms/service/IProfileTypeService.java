package com.task.lms.service;

import com.task.lms.model.entity.ProfileTypes;

import java.util.List;
import java.util.UUID;

public interface IProfileTypeService {

    ProfileTypes save(ProfileTypes t);
    ProfileTypes findById(Integer id);
    ProfileTypes update(ProfileTypes t);
    List<ProfileTypes> findAll();
    void deleteById(Integer id);
}
