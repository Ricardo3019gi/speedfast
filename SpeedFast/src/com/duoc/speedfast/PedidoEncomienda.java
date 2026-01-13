package com.duoc.speedfast;

public class PedidoEncomienda extends Pedido {

    private double pesoKg;

    public PedidoEncomienda(int idPedido, String direccionEntrega, double pesoKg) {
        super(idPedido, direccionEntrega, "Encomienda");
        this.pesoKg = pesoKg;
    }

    @Override
    public void asignarRepartidor() {
        System.out.println("Asignando repartidor para encomienda. Validando peso y embalaje...");
    }

    // Sobrecarga
    public void asignarRepartidor(String nombreRepartidor) {
        if (pesoKg <= 20) {
            System.out.println("Repartidor " + nombreRepartidor +
                    " asignado a encomienda (peso " + pesoKg + " kg validado).");
        } else {
            System.out.println("No se puede asignar repartidor: encomienda supera el peso permitido.");
        }
    }
}