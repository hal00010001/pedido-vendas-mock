package br.com.ambidextrous.builder;

import br.com.ambidextrous.model.Cliente;
import br.com.ambidextrous.model.Pedido;
import lombok.AllArgsConstructor;

public class PedidoBuilder {

    private final Pedido instancia;

    public PedidoBuilder(){
        instancia = new Pedido();
    }

    public Pedido construir(){
        return instancia;
    }

    public PedidoBuilder comValor(double valor){
        instancia.setValor(valor);
        return this;
    }

    public PedidoBuilder para(String nome, String email, String telefone){
        Cliente cliente = new Cliente(nome, email, telefone);
        instancia.setCliente(cliente);
        return this;
    }

}
