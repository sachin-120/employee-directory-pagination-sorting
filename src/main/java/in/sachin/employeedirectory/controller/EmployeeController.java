package in.sachin.employeedirectory.controller;

import in.sachin.employeedirectory.entity.Employee;
import in.sachin.employeedirectory.service.EmployeeService;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/api/employee")
public class EmployeeController{

    private EmployeeService employeeService;

    public EmployeeController(EmployeeService employeeService){
        this.employeeService=employeeService;
    }

    @PostMapping
    public ResponseEntity<Employee> createEmployee(@RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.createEmployee(employee));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Employee> getEmployeeById(@PathVariable Long id){
        return ResponseEntity.ok(employeeService.getEmployeeById(id));
    }

    @GetMapping
    public ResponseEntity<List<Employee>> allEmployee(){
        return ResponseEntity.ok(employeeService.getAllEmployee());
    }

    @DeleteMapping
    public void deleteEmployee(@PathVariable Long id){
        employeeService.deleteEmployee(id);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Employee> updateEmployee(@PathVariable Long id,@RequestBody Employee employee){
        return ResponseEntity.ok(employeeService.updateEmployee(id,employee));
    }

    @GetMapping("/pagination")
    public ResponseEntity<Page<Employee>> getEmployees(@RequestParam(defaultValue = "0") int page,
                                                       @RequestParam(defaultValue = "5") int size){

        return ResponseEntity.ok(employeeService.getEmployeeWithPagination(page,size));
    }

    @GetMapping("/sort")
    public ResponseEntity<List<Employee>> getEmployeeSorted(@RequestParam(defaultValue = "name") String sortby,@RequestParam(defaultValue = "asc") String direction){
        return ResponseEntity.ok(employeeService.getEmployeeSorted(sortby,direction));
    }

    @GetMapping("/sort/map")
    public ResponseEntity<Page<Employee>> getEmployeeAll(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "5") int size,
            @RequestParam(defaultValue = "name") String sortBy,
            @RequestParam(defaultValue = "asc") String direction){

        return ResponseEntity.ok(employeeService.getEmployee(page,size,sortBy,direction));

    }

}