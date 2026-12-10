package in.sachin.employeedirectory.entity;

import jakarta.persistence.*;
import org.springframework.data.annotation.Persistent;
import java.time.LocalDateTime;

@Entity
@Table(name="PaginationSortingPratice")
public class Employee{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(
            nullable = false
    )
    private String name;
    @Column(
            unique = true,
            nullable = false
    )
    private String email;
    private String department;
    private double salary;

    @Persistent
    private LocalDateTime joiningDate;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    public LocalDateTime getJoiningDate() {
        return joiningDate;
    }

    public void setJoiningDate(LocalDateTime joiningDate) {
        this.joiningDate = joiningDate;
    }

    public Employee() {
    }

    public Employee(Long id, String name, String email, String department, double salary, LocalDateTime joiningDate) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.department = department;
        this.salary = salary;
        this.joiningDate = joiningDate;
    }
    @PrePersist
    public void setJoiningDate() {
        this.joiningDate = LocalDateTime.now();
    }

}