package com.example.Ecomerce_AuthService.service;

import com.example.Ecomerce_AuthService.model.Role;
import com.example.Ecomerce_AuthService.repositary.RoleRepositary;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class RoleService {
    private final RoleRepositary roleRepositary;
    private static  final Logger log = LoggerFactory.getLogger(RoleService.class);

    public RoleService(RoleRepositary roleRepositary){
        this.roleRepositary  = roleRepositary;
    }

    public void addRole(String role){
        if(role == null || role.isBlank()){
            log.warn("invalid role : {}",role);
            throw  new IllegalArgumentException("invalid role ");
        }

        if(roleRepositary.existsByName(role)){
            log.warn("role already exist: {}",role);
            throw  new IllegalArgumentException("role already present ");

        }

        Role role1  = new Role();
        role1.setName(role);
        roleRepositary.save(role1);
    }
}
