package com.sathya.restapi.service;


import java.security.PublicKey;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.hibernate.query.NativeQuery.ReturnableResultNode;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.repository.CrudRepository;
import org.springframework.http.HttpEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.sathya.restapi.model.Employee;
import com.sathya.restapi.repository.EmployeeRespository;



@Service
public class EmployeeService {
	@Autowired
	EmployeeRespository employeeRespository;
	public Employee getEmployeebyId;
	private CrudRepository<Employee, Long> employeeRepository;

	public Employee serviceEmployeeData(Employee employee) {
		// TODO Auto-generated method stub
		Employee employees = employeeRespository.save(employee);
		return employees;
	}

	public List<Employee> getAllEmployee() {
	List<Employee>employees = employeeRespository. findAll();
		return (employees);
	}

	public Employee getEmployeeById(Long id) {
	    return employeeRepository.findById(id)
	        .orElseThrow(() -> new RuntimeException("Employee with ID " + id + " not found"));
	}

		
		 void DeleteEmployeeid(long id) {

		    if(employeeRespository.existsById(id)) {
		        employeeRespository.deleteById(id);
		    } else {
		        throw new RuntimeException("notfound");
		    }

		
}

		 public Employee updateEmployeeById(Long id, Employee updateEmployeeDetails) {
			Optional<Employee> optionalEmployee = employeeRepository.findById(id);
			
			Employee existingEmp = optionalEmployee.orElseThrow(() -> new RuntimeException("Emp not find with id"+id));
			
			
			existingEmp.setName(updateEmployeeDetails.getName());
			existingEmp.setGender(updateEmployeeDetails.getGender());
			existingEmp.setDept(updateEmployeeDetails.getDept());
			existingEmp.setSalary(updateEmployeeDetails.getSalary());
		 
		 
		 
		 return employeeRepository.save(existingEmp);
		 }
		 
		 
		 
		 @PutMapping("/employees/{id}")
		 public ResponseEntity<Employee> updateSpecificData(@PathVariable("id") Long id,
		                                                    @RequestBody Map<String, Object> updateDetails) {
		     // Fetch the existing employee by ID or throw exception if not found
		     Employee existingEmployee = employeeRepository.findById(id)
		             .orElseThrow(() -> new RuntimeException("Employee not found with id: " + id));

		     // Iterate over the updateDetails map to update relevant fields
		     updateDetails.forEach((key, value) -> {
		         switch (key) {
		             case "name":
		                 existingEmployee.setName((String) value);
		                 break;
		             case "salary":
		                 // Handle conversion from Object to double safely
		                 if (value instanceof Number) {
		                     existingEmployee.setSalary(((Number) value).doubleValue());
		                 } else {
		                     existingEmployee.setSalary(Double.parseDouble(value.toString()));
		                 }
		                 break;
		             case "dept":
		                 existingEmployee.setDept((String) value);
		                 break;
		             case "gender":
		                 existingEmployee.setGender((String) value);
		                 break;
		             default:
		                 throw new IllegalArgumentException("Invalid field: " + key);
		         }
		     });

		     // Save the updated employee
		     Employee updatedEmployee = employeeRepository.save(existingEmployee);
		     
		     // Return a successful response
		     return ResponseEntity.ok(updatedEmployee);
		 }

		 

		 public Long getCount() {
		Long employeescount = employeeRepository.count();
			return employeescount;
		 }

		 public void deleteAll() {
			 employeeRepository.deleteAll();
			// TODO Auto-generated method stub
			
		 }
}