package com.example.Employee.service;


import com.example.Employee.entity.Employee;
import com.example.Employee.repo.EmployeeRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmployeeService implements EmployeeServiceInterface{

    @Autowired
    private EmployeeRepo employeeRepo;


    @Override
    public Employee saveEmployee(Employee employee) {
        Employee saveEmployee=employeeRepo.save(employee);
        return saveEmployee;
    }

    @Override
    public List<Employee> getAllEmployee() {
        return employeeRepo.findAll();
    }

    @Override
    public Employee getEmpById(Long empidL) {
        return employeeRepo.findById(empidL).get();
    }

    @Override
    public void deleteById(Long empidL) {
        employeeRepo.deleteById(empidL);
    }

    @Override
    public void deleteAll() {
        employeeRepo.deleteAll();
    }

    @Override
    public Employee updateEmployee(Long empidL, Employee employee) {
        return employeeRepo.findById(empidL).map(emp ->{
            emp.setName(employee.getName());
            return employeeRepo.save(emp);
        }).orElse(null);
    }


}
