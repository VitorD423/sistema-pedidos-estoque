package br.com.vitordiego.pedidos.produto;

public class Produto {

    private Long id;
    private String sku;
    private String nome;
    private String marca;
    private String embalagem;
    private BigDecimal preco;
    private LocalDate dataValidade;
    private TipoProduto tipoProduto;
    private StatusProduto status;
    private Categoria categoria;

}