package main.java;

public class EncomendaEstadoSaiuParaEntrega extends EncomendaEstado {

    private EncomendaEstadoSaiuParaEntrega() {}
    private static EncomendaEstadoSaiuParaEntrega instance = new EncomendaEstadoSaiuParaEntrega();
    public static EncomendaEstadoSaiuParaEntrega getInstance() {
        return instance;
    }

    public String getEstado() {
        return "Saiu Para Entrega";
    }

    public boolean entregar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        return true;
    }

    public boolean falhar(Encomenda encomenda) {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        return true;
    }
}
