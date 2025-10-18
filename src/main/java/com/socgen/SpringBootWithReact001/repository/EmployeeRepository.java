package com.socgen.SpringBootWithReact001.repository;

import com.socgen.SpringBootWithReact001.entity.Employee;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface EmployeeRepository extends JpaRepository<Employee, Integer> {

    @Transactional(readOnly = true, propagation = Propagation.REQUIRES_NEW)
    @Query("select emp from Employee emp where emp.id = :eId")
    public Optional<Employee> getEmployeeByIds(@Param("eId") Integer ids);

}

