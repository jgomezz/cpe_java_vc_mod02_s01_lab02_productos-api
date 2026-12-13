package pe.edu.tecsup.productosapi.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import pe.edu.tecsup.productosapi.model.Cliente;

import java.util.Optional;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

    Optional<Cliente> findByEmail(String email);
}
