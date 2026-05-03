package test.java;

import main.java.Encomenda;
import main.java.EncomendaEstadoPostado;
import main.java.EncomendaEstadoEmProcessamento;
import main.java.EncomendaEstadoEmTransito;
import main.java.EncomendaEstadoSaiuParaEntrega;
import main.java.EncomendaEstadoFalhou;
import main.java.EncomendaEstadoEntregue;
import main.java.EncomendaEstadoDevolvido;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class EncomendaTest {

    Encomenda encomenda;

    @BeforeEach
    public void setUp() {
        encomenda = new Encomenda();
    }


    @Test
    public void deveProcessarEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertTrue(encomenda.processar());
        assertEquals(EncomendaEstadoEmProcessamento.getInstance(), encomenda.getEstado());
    }

    @Test
    public void naoDeveRetornarEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.retornar());
    }

    @Test
    public void naoDeveEnviarEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void naoDeveSairParaEntregaEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.sairParaEntrega());
    }

    @Test
    public void naoDeveEntregarEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void naoDeveDevolverEncomendaPostada() {
        encomenda.setEstado(EncomendaEstadoPostado.getInstance());
        assertFalse(encomenda.devolver());
    }



    @Test
    public void naoDeveProcessarEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void deveRetornarEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertTrue(encomenda.retornar());
        assertEquals(EncomendaEstadoPostado.getInstance(), encomenda.getEstado());
    }

    @Test
    public void deveEnviarEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertTrue(encomenda.enviar());
        assertEquals(EncomendaEstadoEmTransito.getInstance(), encomenda.getEstado());
    }

    @Test
    public void naoDeveSairParaEntregaEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertFalse(encomenda.sairParaEntrega());
    }

    @Test
    public void naoDeveEntregarEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void naoDeveDevolverEncomendaEmProcessamento() {
        encomenda.setEstado(EncomendaEstadoEmProcessamento.getInstance());
        assertFalse(encomenda.devolver());
    }


    @Test
    public void naoDeveProcessarEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void deveRetornarEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertTrue(encomenda.retornar());
        assertEquals(EncomendaEstadoEmProcessamento.getInstance(), encomenda.getEstado());
    }

    @Test
    public void naoDeveEnviarEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void deveSairParaEntregaEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertTrue(encomenda.sairParaEntrega());
        assertEquals(EncomendaEstadoSaiuParaEntrega.getInstance(), encomenda.getEstado());
    }

    @Test
    public void naoDeveEntregarEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void naoDeveDevolverEncomendaEmTransito() {
        encomenda.setEstado(EncomendaEstadoEmTransito.getInstance());
        assertFalse(encomenda.devolver());
    }


    @Test
    public void naoDeveProcessarEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void naoDeveRetornarEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertFalse(encomenda.retornar());
    }

    @Test
    public void naoDeveEnviarEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void deveEntregarEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertTrue(encomenda.entregar());
        assertEquals(EncomendaEstadoEntregue.getInstance(), encomenda.getEstado());
    }

    @Test
    public void deveRegistrarFalhaEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertTrue(encomenda.falhar());
        assertEquals(EncomendaEstadoFalhou.getInstance(), encomenda.getEstado());
    }

    @Test
    public void naoDeveDevolverEncomendaSaiuParaEntrega() {
        encomenda.setEstado(EncomendaEstadoSaiuParaEntrega.getInstance());
        assertFalse(encomenda.devolver());
    }


    @Test
    public void naoDeveProcessarEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void naoDeveRetornarEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.retornar());
    }

    @Test
    public void naoDeveEnviarEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void naoDeveSairParaEntregaEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.sairParaEntrega());
    }

    @Test
    public void naoDeveEntregarEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void deveDevolverEncomendaFalhou() {
        encomenda.setEstado(EncomendaEstadoFalhou.getInstance());
        assertTrue(encomenda.devolver());
        assertEquals(EncomendaEstadoDevolvido.getInstance(), encomenda.getEstado());
    }


    @Test
    public void naoDeveProcessarEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void naoDeveRetornarEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.retornar());
    }

    @Test
    public void naoDeveEnviarEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void naoDeveSairParaEntregaEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.sairParaEntrega());
    }

    @Test
    public void naoDeveEntregarEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void naoDeveDevolverEncomendaEntregue() {
        encomenda.setEstado(EncomendaEstadoEntregue.getInstance());
        assertFalse(encomenda.devolver());
    }


    @Test
    public void naoDeveProcessarEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.processar());
    }

    @Test
    public void naoDeveRetornarEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.retornar());
    }

    @Test
    public void naoDeveEnviarEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.enviar());
    }

    @Test
    public void naoDeveSairParaEntregaEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.sairParaEntrega());
    }

    @Test
    public void naoDeveEntregarEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.entregar());
    }

    @Test
    public void naoDeveFalharEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.falhar());
    }

    @Test
    public void naoDeveDevolverEncomendaDevolvida() {
        encomenda.setEstado(EncomendaEstadoDevolvido.getInstance());
        assertFalse(encomenda.devolver());
    }
}
