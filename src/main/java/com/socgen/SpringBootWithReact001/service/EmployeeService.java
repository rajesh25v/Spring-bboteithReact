package com.socgen.SpringBootWithReact001.service;

import com.socgen.SpringBootWithReact001.Dto.EmployeeDto;
import com.socgen.SpringBootWithReact001.entity.Employee;

import java.util.List;

public interface EmployeeService {

    public EmployeeDto createEmployee(Employee employee);

    public EmployeeDto getEmployeeById(Integer id);

    public EmployeeDto getEmployeeByEId(Integer ids);

    public List<EmployeeDto> getAllEmployees();

    public EmployeeDto updateEmployee(Integer id,EmployeeDto empDto);

    public void deleteEmployee(Integer id);
}