package io.github.dp.icompras.produtos.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import io.github.dp.icompras.produtos.model.Produto;

public interface ProdutoRepository extends JpaRepository<Produto, Long> {

}
