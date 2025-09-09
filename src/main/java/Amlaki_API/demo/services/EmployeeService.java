package Amlaki_API.demo.services;

import Amlaki_API.demo.dto.EmployeeDTO;
import Amlaki_API.demo.entities.Employee;
import Amlaki_API.demo.repositories.EmployeeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class EmployeeService {

    @Autowired
    private EmployeeRepository employeeRepository;

    public List<Employee> getAllEmployees(){

        return employeeRepository.findAll();
    }

    public Optional<Employee> getEmployee(Long id){

        return employeeRepository.findById(id);
    }

    public Employee search(String searchTerm){

        return employeeRepository.search(searchTerm);
    }

    public Employee createEmployee(EmployeeDTO employeeDTO){

        Employee employee = new Employee();

        employee.setName(employeeDTO.getName());
        employee.setProject_id(employeeDTO.getProjectId());
        employee.setSalary(employeeDTO.getSalary());
        employee.setDescription(employeeDTO.getDescription());

        return employeeRepository.save(employee);
    }

    public Employee updateEmployee(EmployeeDTO employeeDTO, Long id){

        Employee employee = employeeRepository.findById(id);

        employee.setName(employeeDTO.getName());
        employee.setProject_id(employeeDTO.getProjectId());
        employee.setSalary(employeeDTO.getSalary());
        employee.setDescription(employeeDTO.getDescription());

    }
}
