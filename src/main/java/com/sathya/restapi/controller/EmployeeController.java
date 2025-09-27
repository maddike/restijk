package com.sathya.restapi.controller;

import java.util.List;
import java.util.Map;

import javax.net.ssl.SSLEngineResult.Status;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.http.StreamingHttpOutputMessage.Body;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.sathya.restapi.model.Employee;
import com.sathya.restapi.service.EmployeeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/employes")
public class EmployeeController {
	private static final Employee updateSpecifDetails = null;
	@Autowired
	EmployeeService employeeService;
	public Object employeeservice;
	
	@PostMapping("/save")
	public ResponseEntity<Employee> saveEmployeeData(@RequestBody @Valid Employee employee){
	Employee savedEmployee = employeeService.serviceEmployeeData(employee);
	  
	return ResponseEntity.status(HttpStatus.CREATED)
                         .header("info","data save succesfully")
                         .body(savedEmployee);
	
	}
	
	
	@GetMapping("/getall")
	public ResponseEntity<List<Employee>> getEmployee() {
		List<Employee> Employees = employeeService.getAllEmployee();
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "data retrevired sucessfully")
							 .body(Employees);
				
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable("id") Long id) {
	    Employee employee =  employeeService.getEmployeeById(id);
	    return ResponseEntity.ok(employee);
	}
	
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteEmployeeById(@PathVariable("id") long id) {
	    // Call your service to delete the employee by id, e.g., employeeService.deleteById(id);
	    
	    return ResponseEntity.noContent().build(); // HTTP 204 No Content
	}
	

	
	@PutMapping("/{id}")
		public ResponseEntity<Employee> updateEmployee(@PathVariable("id") Long id, @RequestBody Employee updateEmployeeDetails){
		Employee employee = employeeService.updateEmployeeById(id,updateEmployeeDetails);
		
		return ResponseEntity.status(HttpStatus.OK)
							 .header("info", "Data updatedsucessfully")
							 .body(employee);
	
	}

	


	@PatchMapping("/{id}")
	public ResponseEntity<Employee>UpdateEmpdetalis (@PathVariable("id")Long id, @RequestBody Map<String,Object>updateDetails)
	{
		Employee employee = employeeService.updateEmployeeById(id,updateSpecifDetails);
		return ResponseEntity.status(HttpStatus.OK)
				              .header("info","Data updatedsuccessfully")
				              .body(employee);
				
	}
	
	
	
	@RestController
	@RequestMapping("/employees")
	public class employeeController1 {

	    @Autowired
	    private EmployeeService employeeService;

	    @GetMapping("/count")
	    public ResponseEntity<Long> getEmployeeCount() {
	        Long count = employeeService.getCount();

	        return ResponseEntity.status(HttpStatus.OK)
	                             .header("info", "getEmployeecount")
	                             .body(count);
	    }
	}
	
	

	@RestController
	@RequestMapping("/employees")
	public class employeeController {

	    @Autowired
	    private EmployeeService employeeService;

	    @DeleteMapping("/deleteAll")
	    public ResponseEntity<Void> deleteAllData() {
	        employeeService.deleteAll();
	        return ResponseEntity.noContent().build(); // Returns HTTP 204
	    }
	}
	
	


		              
		    
		    
		
	}
	
	

