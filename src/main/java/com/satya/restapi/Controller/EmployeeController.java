package com.satya.restapi.Controller;

import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.*;
import com.satya.restapi.Service.EmployeeService;
import com.satya.restapi.module.EmployeeModule;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/employees")
public class EmployeeController {

	

//		   		@GetMapping("/greet")
//				public String greetings() {
//				return "Welcome to RESTapi ";
//				}
			
			@Autowired
			EmployeeService employeeService;
		
			@PostMapping("/save")
			public ResponseEntity<EmployeeModule> saveEmployee(@RequestBody @Valid  EmployeeModule employee){
				EmployeeModule savedEmployee = employeeService.saveEmployeeData(employee);
			   
			   return ResponseEntity.status(HttpStatus.CREATED)
					   							  .header("info", "Data Saved Successfully")
					   							  .body(savedEmployee);
			}
		
//			Getting all the Employees at a Time
			@GetMapping("/getAll")
			public ResponseEntity<List<EmployeeModule>> getEmployee(){
				
				List<EmployeeModule> employees =  employeeService.getAllEmployee();
				return ResponseEntity.status(HttpStatus.OK)
									 .header("info", "Data Retrieve SuccessFully")
					     			 .body(employees);
			}
		
//			Getting Employees By Id	
			@GetMapping("/{id}")
			public ResponseEntity<EmployeeModule> getEmployeeData(@PathVariable Long id){
				EmployeeModule employee =  employeeService.getEmployeeById(id);
				return ResponseEntity.ok(employee);
			}
		
//			Deleting Employees By ID
			@DeleteMapping("/{id}")
			public ResponseEntity<Void> deleteEmployeeData(@PathVariable Long id){
				employeeService.deleteEmployeeById(id);
				return ResponseEntity.noContent().build();
			}
			

//			Updating Employee Using Id Whole Data
			@PutMapping("/{id}")
			public ResponseEntity<EmployeeModule> updateEmployee(@PathVariable Long id, @RequestBody EmployeeModule employee)
			{
				EmployeeModule updatedEmp = employeeService.updateEmployeeById(id, employee);
				return ResponseEntity.status(HttpStatus.OK)
									 .header("info", "Data Updated SucessFully")
									 .body(updatedEmp);
			}	
			
			
//			Updating Employee Using Id Specific Data
			@PatchMapping("/{id}")
			public ResponseEntity<EmployeeModule> updateSpecificEmployee(@PathVariable Long id, @RequestBody Map<String, Object> updatedDetails){
				EmployeeModule updatedEmployee = employeeService.updateSpecificEmployeeById(id, updatedDetails);
				return ResponseEntity.status(HttpStatus.OK)
													  .header("info", "Data Updated SuccessFully")
													  .body(updatedEmployee);
			}
			
			
//			Adding Bulk Employees
			@PostMapping("/bulk")
			public ResponseEntity<List<EmployeeModule>> addAllEmployees(@RequestBody List<EmployeeModule> employees){
				List<EmployeeModule> bulkEmployees = employeeService.addBulkEmployee(employees);
				return ResponseEntity.status(HttpStatus.CREATED)
													  .header("info", "Data Saved SucessFully")
													  .body(bulkEmployees);
			}
			
			
//			Counting All the Employees 
			@GetMapping("/count")
			public ResponseEntity<Long> getCountOfEmployees(){
				Long count = employeeService.getAllEmployeesCount();
				return ResponseEntity.status(HttpStatus.OK)
													  .header("info", "Data Count Sucess")
													  .body(count);
			}
			
//			Delete All the Employees
			@DeleteMapping("/deleteAll")
			public ResponseEntity<Void> deleteAll()
			{
				employeeService.deleteAllEmployee();
				return ResponseEntity.noContent().build();
			}
		
		
		
		
		
		
		
	}