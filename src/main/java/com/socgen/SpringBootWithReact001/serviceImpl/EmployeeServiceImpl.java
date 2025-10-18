package com.socgen.SpringBootWithReact001.serviceImpl;

import com.socgen.SpringBootWithReact001.Dto.EmployeeDto;
import com.socgen.SpringBootWithReact001.entity.Employee;
import com.socgen.SpringBootWithReact001.exception.ResourceNotFoundException;
import com.socgen.SpringBootWithReact001.mapper.EmployeeMapper;
import com.socgen.SpringBootWithReact001.repository.AddressRepository;
import com.socgen.SpringBootWithReact001.repository.EmployeeRepository;
import com.socgen.SpringBootWithReact001.service.EmployeeService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class EmployeeServiceImpl implements EmployeeService {

    private Logger log = LoggerFactory.getLogger((EmployeeServiceImpl.class));

    @Autowired
    private EmployeeRepository employeeRepository;

    @Autowired
    private AddressRepository addressRepository;

    @Override
    @Transactional
    public EmployeeDto createEmployee(Employee employee) {
        if (StringUtils.hasText(employee.getEmail())) {
            // Save employee first
            Employee savedEmployee = employeeRepository.save(employee);

            // Ensure addresses are linked to the saved employee
            if (employee.getAddress() != null && !employee.getAddress().isEmpty()) {
                employee.getAddress().forEach(address -> address.setEmployee(savedEmployee));
                addressRepository.saveAll(employee.getAddress());  // Save associated addresses
            }

            return EmployeeMapper.mapToEmployeeDto(savedEmployee);
        }
        return null;
    }


    @Override
    public EmployeeDto getEmployeeById(Integer id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee is not exist with given id : " + id));
        return EmployeeMapper.mapToEmployeeDto(employee);
    }

    @Override
    public EmployeeDto getEmployeeByEId(Integer ids) {
        log.info(String.format("STARTED:: %s getEmployeeByEId method. Employee Id :: %d", this.getClass(), ids));

        Optional<Employee> employee = employeeRepository.getEmployeeByIds(ids);

        if (employee.isEmpty()) {
            log.warn(String.format("No Employee found with id: %d", ids));
            return new EmployeeDto(); // Return an empty DTO
        }

        EmployeeDto employeeDto = EmployeeMapper.mapToEmployeeDto(employee.get());
        log.info(String.format("ENDED :: %s getEmployeeByEId method  successfully :: Employee Record -- %s", this.getClass(), employeeDto));

        return employeeDto;
    }


    @Override
    public List<EmployeeDto> getAllEmployees() {
        List<Employee> employee = employeeRepository.findAll();
        return employee.stream().map((emp) -> EmployeeMapper.mapToEmployeeDto(emp)).collect(Collectors.toList());
    }

    @Override
    public EmployeeDto updateEmployee(Integer id, EmployeeDto empDto) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee not exist with given id: " + id));
        employee.setfName(empDto.getfName());
        employee.setLname(empDto.getLname());
        employee.setEmail(empDto.getEmail());
        employee.setRole(empDto.getRole());
        Employee employee1 = employeeRepository.save(employee);
        return EmployeeMapper.mapToEmployeeDto(employee1);
    }

    @Override
    public void deleteEmployee(Integer id) {
        Employee employee = employeeRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Employee is not exist with given id : " + id));

        employeeRepository.deleteById(id);
    }
}
