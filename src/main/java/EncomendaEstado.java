package main.java;

public abstract class EncomendaEstado {

    public abstract String getEstado();

    public boolean processar(Encomenda encomenda) {
        return false;
    }

    public boolean retornar(Encomenda encomenda) {
        return false;
    }

    public boolean enviar(Encomenda encomenda) {
        return false;
    }

    public boolean sairParaEntrega(Encomenda encomenda) {
        return false;
    }

    public boolean entregar(Encomenda encomenda) {
        return false;
    }

    public boolean falhar(Encomenda encomenda) {
        return false;
    }

    public boolean devolver(Encomenda encomenda) {
        return false;
    }
}
