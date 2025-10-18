package com.socgen.SpringBootWithReact001.mapper;

import com.socgen.SpringBootWithReact001.Dto.AddressDto;
import com.socgen.SpringBootWithReact001.Dto.EmployeeDto;
import com.socgen.SpringBootWithReact001.entity.Address;
import com.socgen.SpringBootWithReact001.entity.Employee;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class EmployeeMapper {

    // Convert Employee entity to EmployeeDto
    public static EmployeeDto mapToEmployeeDto(Employee employee) {
        if (employee == null) {
            return null; // Or throw a custom exception if needed
        }
        EmployeeDto employeeDto = new EmployeeDto();
        employeeDto.setId(employee.getId());
        employeeDto.setfName(employee.getfName());
        employeeDto.setLname(employee.getLname());
        employeeDto.setEmail(employee.getEmail());
        employeeDto.setRole(employee.getRole());
        employeeDto.setAddressList(mapToAddressDtos(employee.getAddress())); // This will safely handle null
        return employeeDto;
    }


    // Convert Address entity to AddressDto
    public static AddressDto mapToAddressDto(Address address) {
        AddressDto addressDto = new AddressDto();
        addressDto.setId(address.getId());
        addressDto.setStreat(address.getStreet());
        addressDto.setLocation(address.getLocation());
        addressDto.setCountry(address.getCountry());
        return addressDto;
    }

    // Convert list of Address entities to list of AddressDtos
    public static List<AddressDto> mapToAddressDtos(List<Address> addressList) {
        if (addressList == null) {
            return new ArrayList<>(); // Return an empty list if null
        }
        return addressList.stream()
                .map(EmployeeMapper::mapToAddressDto)
                .collect(Collectors.toList());
    }

}
