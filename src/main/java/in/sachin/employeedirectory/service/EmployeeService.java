package in.sachin.employeedirectory.service;

import in.sachin.employeedirectory.entity.Employee;
import in.sachin.employeedirectory.repository.EmployeeRepiository;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.Optional;

@Service
public class EmployeeService {

    private EmployeeRepiository employeeRepiository;

    public EmployeeService(EmployeeRepiository employeeRepiository){
        this.employeeRepiository=employeeRepiository;
    }

    public Employee createEmployee(Employee employee){
        return employeeRepiository.save(employee);
    }

    public Employee getEmployeeById(Long id) {
        Optional<Employee> employeeOptional = employeeRepiository.findById(id);

        if (employeeOptional.isPresent()) {
            return employeeOptional.get();
        }

        throw new RuntimeException("User Not Found:-" + id);
    }

    public List<Employee> getAllEmployee(){
        List<Employee> allEmployee=employeeRepiository.findAll();

        return allEmployee;
    }

    public void deleteEmployee(Long id) {
        employeeRepiository.deleteById(id);
    }

    public Employee updateEmployee(Long id,Employee employee){

        Optional<Employee> employee1=employeeRepiository.findById(id);

        if(employee1.isPresent()){

            Employee employee2=employee1.get();

            employee2.setDepartment(employee.getDepartment());
            employee2.setEmail(employee.getEmail());
            employee2.setJoiningDate(employee.getJoiningDate());
            employee2.setName(employee.getName());
            employee2.setSalary(employee.getSalary());

            return employeeRepiository.save(employee2);
        }

        throw new RuntimeException("User Not Found id:"+id);
    }

    //================================//

    public Page<Employee> getEmployeeWithPagination(int page, int size) {

        Pageable pageable = PageRequest.of(page, size);
        return employeeRepiository.findAll(pageable);
    }

    //======================================//

    public List<Employee> getEmployeeSorted(String sortBy,String direction){

        Sort sort=direction.equalsIgnoreCase("desc")
                ? Sort.by(Sort.Direction.DESC,sortBy):Sort.by(Sort.Direction.ASC,sortBy);

        return employeeRepiository.findAll(sort);
    }

    public Page<Employee> getEmployee(int page,int size,String sortBy,String direction){

        Sort sort=direction.equalsIgnoreCase("DESC")
                ?Sort.by(Sort.Direction.DESC,sortBy)
                :Sort.by(Sort.Direction.ASC,sortBy);
        Pageable pageable=PageRequest.of(page,size,sort);
        return employeeRepiository.findAll(pageable);
    }

}
