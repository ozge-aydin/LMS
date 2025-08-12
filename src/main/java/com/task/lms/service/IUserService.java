package com.task.lms.service;

import com.task.lms.model.entity.Users;

import java.util.UUID;

public interface IUserService  extends IService<Users>{

    Users findByEmail(String email);
}
