package main.java;

public class EncomendaEstadoEmProcessamento extends EncomendaEstado {

    private EncomendaEstadoEmProcessamento() {}
    private static EncomendaEstadoEmProcessamento instance = new EncomendaEstadoEmProcessamento();
    public static EncomendaEstadoEmProcessamento getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Em Processamento";
    }

    public boolean retornar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        return true;
    }

    public boolean enviar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        return true;
    }
}
