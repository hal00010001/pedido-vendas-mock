package br.com.ambidextrous.service;

import br.com.ambidextrous.model.Pedido;
import br.com.ambidextrous.notification.NotificadorEmail;
import br.com.ambidextrous.notification.NotificadorSMS;
import br.com.ambidextrous.repository.Pedidos;

public class PedidoService {

    private Pedidos pedidos;
    private NotificadorEmail notificadorEmail;
    private NotificadorSMS notificadorSMS;

    public PedidoService(Pedidos pedidos, NotificadorEmail notificadorEmail, NotificadorSMS notificadorSMS){
        this.pedidos = pedidos;
        this.notificadorEmail = notificadorEmail;
        this.notificadorSMS = notificadorSMS;
    }

    public double lancar(Pedido pedido){

        double imposto = pedido.getValor() * 0.1;
        pedidos.save(pedido);
        notificadorEmail.enviar(pedido);
        notificadorSMS.notificar(pedido);

        return imposto;

    }

}
