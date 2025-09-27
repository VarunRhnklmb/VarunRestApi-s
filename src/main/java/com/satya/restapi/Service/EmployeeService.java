package com.satya.restapi.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.satya.restapi.RestApiApplication;
import com.satya.restapi.EmployeeExceptions.EmployeeNotFoundException;
import com.satya.restapi.EmployeeExceptions.IllegalDepartmentArgumentException;
import com.satya.restapi.Repository.EmployeeRepository;
import com.satya.restapi.module.EmployeeModule;

import java.util.List;
import java.util.Map;

@Service
public class EmployeeService {

    private final RestApiApplication restApiProjectApplication;

    @Autowired
    EmployeeRepository employeeRepository;

    EmployeeService(RestApiApplication restApiProjectApplication) {
        this.restApiProjectApplication = restApiProjectApplication;
    }

    public EmployeeModule saveEmployeeData(EmployeeModule employee) {

        // 1. Department validation
        String department = employee.getDepartment().trim().toLowerCase();
        if (department.equals("hr") || department.equals("dev") || department.equals("test")) {
            employee.setDepartment(department.substring(0, 1).toUpperCase() + department.substring(1));
        } else {
            throw new IllegalDepartmentArgumentException("Only HR, Dev, or Test is allowed");
        }

        // 2. Gender validation (optional, uncomment if needed)
        /*
        String gender = employee.getGender().trim();
        if (gender.equalsIgnoreCase("Male")) {
            employee.setGender("M");
        } else if (gender.equalsIgnoreCase("Female")) {
            employee.setGender("F");
        } else {
            throw new InvalidGenderException("Invalid gender. Only 'M' or 'F' are accepted.");
        }
        */

        // 3. Salary calculation
        double salary = employee.getSalary();
        double pf = salary * 0.05;
        double totalSalary;

        if (salary > 30000) {
            double bonus = salary * 0.10;
            double tax = salary * 0.30;
            totalSalary = salary + bonus - pf - tax;
        } else {
            totalSalary = salary - pf;
        }
        employee.setSalary(totalSalary);

        return employeeRepository.save(employee);
    }

    // Fetching all Employees
    public List<EmployeeModule> getAllEmployee() {
        return employeeRepository.findAll();
    }

    // Fetching Employee Using Id
    public EmployeeModule getEmployeeById(Long id) {
        return employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));
    }

    // Deleting Employee Using ID
    public void deleteEmployeeById(Long id) {
        if (employeeRepository.existsById(id)) {
            employeeRepository.deleteById(id);
        } else {
            throw new EmployeeNotFoundException("Employee with id " + id + " not found");
        }
    }

    // Updating Employee Using Id
    public EmployeeModule updateEmployeeById(Long id, EmployeeModule employee) {
        EmployeeModule existingEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));

        existingEmp.setName(employee.getName());
        existingEmp.setDepartment(employee.getDepartment());
        existingEmp.setGender(employee.getGender());
        existingEmp.setSalary(employee.getSalary());

        return employeeRepository.save(existingEmp);
    }

    public EmployeeModule updateSpecificEmployeeById(Long id, Map<String, Object> updatedDetails) {
        EmployeeModule existingEmp = employeeRepository.findById(id)
                .orElseThrow(() -> new EmployeeNotFoundException("Employee with id " + id + " not found"));

        updatedDetails.forEach((k, v) -> {
            switch (k) {
                case "name":
                    existingEmp.setName((String) v);
                    break;
                case "salary":
                    existingEmp.setSalary((Double) v);
                    break;
                case "gender":
                    existingEmp.setGender((String) v);
                    break;
                case "department":
                    existingEmp.setDepartment((String) v);
                    break;
                default:
                    throw new IllegalDepartmentArgumentException("Invalid update key: " + k);
            }
        });
        return employeeRepository.save(existingEmp);
    }

    public List<EmployeeModule> addBulkEmployee(List<EmployeeModule> employees) {
        return employeeRepository.saveAll(employees);
    }

    public long getAllEmployeesCount() {
        return employeeRepository.count();
    }

    public void deleteAllEmployee() {
        employeeRepository.deleteAll();
    }
}
