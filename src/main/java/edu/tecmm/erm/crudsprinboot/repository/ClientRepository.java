package edu.tecmm.erm.crudsprinboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import edu.tecmm.erm.crudsprinboot.model.Client;

public interface ClientRepository extends JpaRepository<Client, Long> {
}