package io.github.dp.icompras.clientes.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import io.github.dp.icompras.clientes.model.Cliente;
import io.github.dp.icompras.clientes.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class ClienteService {

  private final ClienteRepository repository;

  public Cliente salvar(Cliente cliente) {
    return repository.save(cliente);
  }

  public Optional<Cliente> obterPorCodigo(Long codigo) {
    return repository.findById(codigo);
  }
}
