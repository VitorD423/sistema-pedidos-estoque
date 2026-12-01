package br.com.vitordiego.pedidos.produto;

import java.math.BigDecimal;
import java.time.LocalDate;
import br.com.vitordiego.pedidos.categoria.Categoria;

public class Produto {
    private Long id;
    private String sku;
    private String nome;
    private String marca;
    private String embalagem;
    private BigDecimal preco;
    private LocalDate dataValidade;
    private TipoProduto tipoProduto;
    private StatusProduto status = StatusProduto.ATIVO;
    private Categoria categoria;


    public Produto(String nome, String marca, String embalagem, BigDecimal preco,
                   TipoProduto tipoProduto, Categoria categoria, LocalDate dataValidade) {
        this.id = GeradorId.gerar();

        if (nome == null || nome.isBlank()) {
            throw new IllegalArgumentException("Nome do produto é obrigatório");
        }

        this.nome = nome;

        if (marca == null || marca.isBlank()) {
            throw new IllegalArgumentException("Marca do produto é obrigatória");
        }

        this.marca = marca;

        if (embalagem == null || embalagem.isBlank()) {
            throw new IllegalArgumentException("Embalagem do produto é obrigatória");
        }

        this.embalagem = embalagem;


        if (preco == null || preco.compareTo(BigDecimal.ZERO) <= 0){
            throw new IllegalArgumentException("Preço deve ser maior que zero");
        }

        this.preco = preco;

        if (tipoProduto == null){
            throw new IllegalArgumentException("Tipo do produto não pode ser nulo");
        }
        this.tipoProduto = tipoProduto;

        if (categoria == null){
            throw new IllegalArgumentException("Categoria do produto não pode ser nula");
        }
        this.categoria = categoria;

        if (tipoProduto == TipoProduto.PERECIVEL && dataValidade == null) {
            throw new IllegalArgumentException(
                    "Produtos perecíveis precisam de uma data de validade"
            );
        }

        if (tipoProduto == TipoProduto.PERECIVEL && dataValidade != null && dataValidade.isBefore(LocalDate.now())){
            throw new IllegalArgumentException("Data de validade não pode estar no passado");
        }
        this.dataValidade = dataValidade;
    }


}


