package com.sanjeeban.AdminService.repositories;

import com.sanjeeban.AdminService.entities.Admin;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.Optional;

public interface AdminRepository extends JpaRepository<Admin,Long> {

    @Query("SELECT T FROM Admin T")
    public Optional<List<Admin>> getAllAdmins();

}
