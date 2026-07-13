package com.sinuhe.test.springboot.repositories;
import com.sinuhe.test.springboot.entities.User;
import org.springframework.data.repository.CrudRepository;

public interface UserRepository extends CrudRepository<User, Long> {
    // La interfaz recibe el entity User y Long para el ID del user, para realizar las operaciones
}
