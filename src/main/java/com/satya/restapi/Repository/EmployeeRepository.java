package com.satya.restapi.Repository;


import org.springframework.data.jpa.repository.JpaRepository;
import com.satya.restapi.module.EmployeeModule;

public interface EmployeeRepository extends JpaRepository<EmployeeModule, Long> {
}