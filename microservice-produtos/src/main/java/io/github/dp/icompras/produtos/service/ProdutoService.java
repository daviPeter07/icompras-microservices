package io.github.dp.icompras.produtos.service;

import java.util.Optional;

import org.springframework.stereotype.Service;

import io.github.dp.icompras.produtos.model.Produto;
import io.github.dp.icompras.produtos.repository.ProdutoRepository;
import lombok.RequiredArgsConstructor;

@Service
//anotacao lombok que gera um construtor com todos os atributos finais da classe (injecoes com final)
@RequiredArgsConstructor
public class ProdutoService {

  private final ProdutoRepository repository;
  
  public Produto salvar(Produto produto) {
    return repository.save(produto);
  }

  public Optional<Produto> obterPorCodigo(Long codigo) {
    return repository.findById(codigo);
  }

}
