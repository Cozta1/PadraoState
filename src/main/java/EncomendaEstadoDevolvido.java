package main.java;

public class EncomendaEstadoDevolvido extends EncomendaEstado {

    private EncomendaEstadoDevolvido() {}
    private static EncomendaEstadoDevolvido instance = new EncomendaEstadoDevolvido();
    public static EncomendaEstadoDevolvido getInstance() {
        return instance;
    }

    @Override
    public String getEstado() {
        return "Devolvido ao Remetente";
    }
}
