package com.duoc.speedfast;

public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega) {
        super(idPedido, direccionEntrega, "Compra Express");
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor más cercano con disponibilidad inmediata.");
    }

    // Sobrecarga
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Repartidor " + nombreRepartidor +
                " asignado por cercanía y disponibilidad inmediata.");
    }
}
