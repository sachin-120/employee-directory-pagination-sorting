package in.sachin.employeedirectory.repository;

import in.sachin.employeedirectory.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EmployeeRepiository extends JpaRepository<Employee,Long> {



}