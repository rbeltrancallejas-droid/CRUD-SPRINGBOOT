package edu.tecmm.erm.crudsprinboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.tecmm.erm.crudsprinboot.model.Customer;

public interface CustomerRepository extends JpaRepository<Customer, Long> {
}