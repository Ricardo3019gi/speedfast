package com.duoc.speedfast;

public class main {

    public static void main(String[] args) {

        Pedido pedido1 = new PedidoComida(1, "Av. Siempre Viva 742");
        Pedido pedido2 = new PedidoEncomienda(2, "Calle Los Pinos 123", 15);
        Pedido pedido3 = new PedidoExpress(3, "Mall Central");

        System.out.println("=== Asignación sin nombre ===");
        pedido1.asignarRepartidor();
        pedido2.asignarRepartidor();
        pedido3.asignarRepartidor();

        System.out.println("\n=== Asignación con nombre ===");
        pedido1.asignarRepartidor("Carlos");
        pedido2.asignarRepartidor("Ana");
        pedido3.asignarRepartidor("Pedro");
    }
}