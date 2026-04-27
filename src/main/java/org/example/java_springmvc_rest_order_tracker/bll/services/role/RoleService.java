package org.example.java_springmvc_rest_order_tracker.bll.services.role;

import org.example.java_springmvc_rest_order_tracker.dal.entities.Role;

import java.util.List;
import java.util.UUID;

public interface RoleService {
    List<Role> findAll();
    Role findById(UUID id);
    Role save(Role role);
    void delete(UUID id);
}