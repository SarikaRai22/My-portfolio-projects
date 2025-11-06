package com.employee.management.repo;

import org.springframework.data.jpa.repository.JpaRepository;
 
import com.employee.management.entities.Employee;
 
public interface EmployeeRepository extends JpaRepository<Employee, Integer>{
	 Employee getByName(String name);
 
	    Employee findByName(String name);
}