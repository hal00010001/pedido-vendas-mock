package br.com.ambidextrous.service;

import br.com.ambidextrous.builder.PedidoBuilder;
import br.com.ambidextrous.model.Pedido;
import br.com.ambidextrous.notification.NotificadorEmail;
import br.com.ambidextrous.notification.NotificadorSMS;
import br.com.ambidextrous.repository.Pedidos;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import static org.junit.jupiter.api.Assertions.*;

class PedidoServiceTest {

    private PedidoService pedidoService;
    private Pedido pedido;

    @Mock
    private Pedidos pedidos;

    @Mock
    private NotificadorEmail notificadorEmail;

    @Mock
    private NotificadorSMS notificadorSMS;

    @BeforeEach
    void setup(){
        MockitoAnnotations.initMocks(this);
        NotificadorEmail notificadorEmail = new NotificadorEmail();
        NotificadorSMS notificadorSMS = new NotificadorSMS();
        pedidoService = new PedidoService(pedidos, notificadorEmail, notificadorSMS);
        pedido = new PedidoBuilder()
                .comValor(100.0)
                .para("João", "joao@gmail.com", "99999-0000")
                .construir();
    }

    @Test
    void deveCalcularOImposto() throws Exception {
        double imposto = pedidoService.lancar(pedido);
        assertEquals(10.0, imposto, 0.0001);
    }

    @Test
    void deveSalvarPedidoNoBancoDeDados(){
        pedidoService.lancar(pedido);
        Mockito.verify(pedidos).save(pedido);
    }

    @Test
    void deveNotificarPorEmail() throws Exception {
        pedidoService.lancar(pedido);
        Mockito.verify(notificadorEmail).enviar(pedido);
    }

    @Test
    void deveNotifcarPorSMS() throws Exception {
        pedidoService.lancar(pedido);
        Mockito.verify(notificadorSMS).notificar(pedido);
    }



}