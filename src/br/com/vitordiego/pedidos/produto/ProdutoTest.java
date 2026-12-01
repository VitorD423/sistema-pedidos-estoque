package br.com.vitordiego.pedidos.produto;

public class ProdutoTest {
    public static void main(String[] args) {
        String nome = "Arroz";

        String abreviacao = nome.substring(0,3).toUpperCase();

        System.out.println(abreviacao);
    }
}
