package br.com.vitordiego.pedidos.produto;

public class GeradorId {
    private static long ultimoID = 0;

    public static long gerar() {
        ultimoID++;
        return ultimoID;
    }
}
