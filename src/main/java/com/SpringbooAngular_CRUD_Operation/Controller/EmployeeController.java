package com.SpringbooAngular_CRUD_Operation.Controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.SpringbooAngular_CRUD_Operation.Entity.Employee;
import com.SpringbooAngular_CRUD_Operation.Repository.EmployeeRepository;
import com.SpringbooAngular_CRUD_Operation_Exception.ResourceNotFoundException;



//by using this annotation  tell to the spring container this class is request 
//handler class

@RestController
public class EmployeeController {

	@Autowired
	private EmployeeRepository empRepo;
	
	@GetMapping("/Employees")
	public List<Employee> getEmployees()
	{
		return empRepo.findAll();
	}
	
	@PostMapping("/employees")
	public Employee CreateEmployee(@RequestBody Employee employee) //data coming in this employee object so it is not
	//cable so we have taken @RequestBody  it means its coming from body
	{
		return empRepo.save(employee);
	}
	
	@GetMapping("/employees/{Id}")
	public ResponseEntity<Employee> getEmployeeById(@PathVariable Integer Id)
	{
	Employee employee= empRepo.findById(Id).orElseThrow(()-> new ResourceNotFoundException("Employee Not Found with Provided Id"+ Id));
	return ResponseEntity.ok(employee);
	}
	
	@PutMapping("/employees/{Id}")
	public ResponseEntity<Employee> updateEmployee(@PathVariable Integer Id, @RequestBody Employee employeeDetails){
		Employee employee = empRepo.findById(Id).orElseThrow(()->new ResourceNotFoundException("Employee Not Found with Provided Id"+ Id));
	
employee.setFirstName(employeeDetails.getFirstName());	
employee.setLastName(employeeDetails.getLastName());
employee.setSalary(employeeDetails.getSalary());
empRepo.save(employee);
return ResponseEntity.ok(employee);

	}
   
   @DeleteMapping("/employees/{Id}")
   public ResponseEntity<Map<String, Boolean>> deleteEmployee(@PathVariable Integer Id )
	 {
		Employee employee = empRepo.findById(Id).orElseThrow(()->new ResourceNotFoundException("Employee Not Found with Provided Id"+ Id));
  empRepo.delete(employee);
   Map<String, Boolean> response = new HashMap<String, Boolean>();
   response.put("Deleted", Boolean.TRUE);
   return ResponseEntity.ok(response);
  
  
	}
	

}