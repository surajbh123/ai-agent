package com.db.workflow.service.mapper;

import org.springframework.beans.BeanUtils;
import org.springframework.stereotype.Component;

@Component
public class UserMapper {

    public com.db.workflow.service.Entity.User toEntity(com.example.dbcommon.User commonUser) {
        if (commonUser == null) {
            return null;
        }
        
        com.db.workflow.service.Entity.User entity = new com.db.workflow.service.Entity.User();
        BeanUtils.copyProperties(commonUser, entity);
        
        return entity;
    }

    public com.example.dbcommon.User toDTO(com.db.workflow.service.Entity.User entity) {
        if (entity == null) {
            return null;
        }
        
        com.example.dbcommon.User dto = new com.example.dbcommon.User();
        BeanUtils.copyProperties(entity, dto);
        
        return dto;
    }
}
