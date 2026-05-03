package main.java;

public class EncomendaEstadoFalhou extends EncomendaEstado {

    private EncomendaEstadoFalhou() {}
    private static EncomendaEstadoFalhou instance = new EncomendaEstadoFalhou();
    public static EncomendaEstadoFalhou getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Tentativa de Entrega Falhou";
    }

    public boolean devolver(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        return true;
    }
}
