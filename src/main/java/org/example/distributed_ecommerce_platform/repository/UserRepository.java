package org.example.distributed_ecommerce_platform.repository;

import org.example.distributed_ecommerce_platform.models.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface UserRepository extends JpaRepository<User, Long> {

}
