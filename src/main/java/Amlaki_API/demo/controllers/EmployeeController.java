package Amlaki_API.demo.controllers;

import Amlaki_API.demo.entities.Employee;
import Amlaki_API.demo.services.EmployeeService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/employees")
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    @GetMapping
    public ResponseEntity<Map<String,Object>> getAllEmployees(){

        List<Employee> employees = employeeService.getAllEmployees();

        Map<String,Object> response = new HashMap<>();
        response.put("employees" , employees);


    }
}
