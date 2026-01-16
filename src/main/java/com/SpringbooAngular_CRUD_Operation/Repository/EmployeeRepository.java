package com.SpringbooAngular_CRUD_Operation.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.SpringbooAngular_CRUD_Operation.Entity.Employee;

@Repository //bcoz by this we have to perform database related things(crud ioeration data values handle bythis)
public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

}
