package io.github.dp.icompras.clientes.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.dp.icompras.clientes.model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long> {

}
