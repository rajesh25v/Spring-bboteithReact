package com.socgen.SpringBootWithReact001.controller;

import com.socgen.SpringBootWithReact001.Dto.EmployeeDto;
import com.socgen.SpringBootWithReact001.entity.Employee;
import com.socgen.SpringBootWithReact001.service.EmployeeService;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RequestMapping("/api/v1/employee")
@RestController
@NoArgsConstructor
@CrossOrigin(origins = "http://localhost:3000", allowedHeaders = "*", methods = {RequestMethod.GET, RequestMethod.POST,RequestMethod.PUT,RequestMethod.OPTIONS})
public class EmployeeController {

    @Autowired
    private EmployeeService employeeService;

    private Logger log = LoggerFactory.getLogger((EmployeeController.class));

    @PostMapping("/create")
    public ResponseEntity<EmployeeDto> createEmployee(@RequestBody Employee employee) {
        EmployeeDto employeeDto1 = employeeService.createEmployee((employee));
        System.out.println(employeeDto1);
        return new ResponseEntity<>(employeeDto1, HttpStatus.CREATED);
    }

    @GetMapping("{id}")
    public ResponseEntity<EmployeeDto> getEmployeeById(@PathVariable Integer id) {
        log.info(String.format("STARTED ::  %s getEmployeeById method !",id));
        EmployeeDto employeeDto = employeeService.getEmployeeByEId(id);

        log.info(String.format("ENDED ::  %s getEmployeeById method ! %s",id,employeeDto.getRole() ));
        return ResponseEntity.ok(employeeDto);
    }

    @GetMapping
    public ResponseEntity<List<EmployeeDto>> getAllEmployees() {
        List<EmployeeDto> employeeDtos = employeeService.getAllEmployees();
        return ResponseEntity.ok(employeeDtos);
    }


    @PutMapping("{id}")
    public ResponseEntity<EmployeeDto> updateEmployee(@PathVariable Integer id,@RequestBody EmployeeDto employeeDto){
        EmployeeDto employeeDto1=employeeService.updateEmployee(id,employeeDto);
        return ResponseEntity.ok(employeeDto1);
    }

    @DeleteMapping("{id}")
    public ResponseEntity<String> deleteEmployee(@PathVariable("id") Integer empId){
        employeeService.deleteEmployee(empId);
        return ResponseEntity.ok("Employee deleted successfully !");
    }
}
