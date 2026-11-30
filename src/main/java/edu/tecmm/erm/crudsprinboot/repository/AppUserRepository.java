package edu.tecmm.erm.crudsprinboot.repository;

import edu.tecmm.erm.crudsprinboot.model.AppUser;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface AppUserRepository extends JpaRepository<AppUser, Long> {
    Optional<AppUser> findByUsername(String username);
}