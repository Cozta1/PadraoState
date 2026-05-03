package main.java;

public class Encomenda {

    private EncomendaEstado estado;

    public Encomenda() {
        this.estado = EncomendaEstadoPostado.getInstance();
    }

    public void setEstado(EncomendaEstado estado) {
        this.estado = estado;
    }

    public boolean processar() {
        return estado.processar(this);
    }

    public boolean retornar() {
        return estado.retornar(this);
    }

    public boolean enviar() {
        return estado.enviar(this);
    }

    public boolean sairParaEntrega() {
        return estado.sairParaEntrega(this);
    }

    public boolean entregar() {
        return estado.entregar(this);
    }

    public boolean falhar() {
        return estado.falhar(this);
    }

    public boolean devolver() {
        return estado.devolver(this);
    }

    public String getNomeEstado() {
        return estado.getEstado();
    }

    public EncomendaEstado getEstado() {
        return estado;
    }
}
