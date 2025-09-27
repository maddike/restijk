package com.sathya.restapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sathya.restapi.model.Employee;

public interface EmployeeRespository extends JpaRepository<Employee, Long>{
	
	public Employee save(Employee employee);


}
