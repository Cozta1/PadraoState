package main.java;

public class EncomendaEstadoEntregue extends EncomendaEstado {

    private EncomendaEstadoEntregue() {}
    private static EncomendaEstadoEntregue instance = new EncomendaEstadoEntregue();
    public static EncomendaEstadoEntregue getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Entregue";
    }
}
