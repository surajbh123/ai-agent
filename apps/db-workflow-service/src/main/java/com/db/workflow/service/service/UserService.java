package com.db.workflow.service.service;

import com.db.workflow.service.Entity.User;
import com.db.workflow.service.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class UserService {

    @Autowired
    private UserMapper userMapper;

    public User saveUser(com.example.dbcommon.User commonUser) {
        User entity = userMapper.toEntity(commonUser);
        return entity;
    }

    public com.example.dbcommon.User getUserById(String userId) {
        User entity = new User();
        entity.setUserId(userId);
        entity.setFirstName("John");
        entity.setLastName("Doe");
        return userMapper.toDTO(entity);
    }
}
