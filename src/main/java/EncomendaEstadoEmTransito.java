package main.java;

public class EncomendaEstadoEmTransito extends EncomendaEstado {

    private EncomendaEstadoEmTransito() {}
    private static EncomendaEstadoEmTransito instance = new EncomendaEstadoEmTransito();
    public static EncomendaEstadoEmTransito getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Em Transito";
    }

    public boolean retornar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        return true;
    }

    public boolean sairParaEntrega(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        return true;
    }
}
