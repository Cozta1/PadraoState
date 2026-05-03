package main.java;

public class EncomendaEstadoPostado extends EncomendaEstado {

    private EncomendaEstadoPostado() {}
    private static EncomendaEstadoPostado instance = new EncomendaEstadoPostado();
    public static EncomendaEstadoPostado getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Postado";
    }

    public boolean processar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        return true;
    }
}
