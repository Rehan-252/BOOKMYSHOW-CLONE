package org.cfs.bookmyshow.Repository;

import org.cfs.bookmyshow.Entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepository extends JpaRepository<User,Long> {

    Optional<User> findByUserEmail(String email);
    boolean existsByUserEmail(String email);
}
