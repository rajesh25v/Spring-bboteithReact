package com.socgen.SpringBootWithReact001.repository;

import com.socgen.SpringBootWithReact001.entity.Address;
import org.springframework.data.jpa.repository.JpaRepository;

public interface AddressRepository extends JpaRepository<Address,Integer> {
}
