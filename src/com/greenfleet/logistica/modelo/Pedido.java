package com.greenfleet.logistica.modelo;

public class Pedido {

    private final String idPedido;
    private final String origem;
    private final String destino;
    private final String tipoCarga;
    private final double pesoKg;

    public Pedido(String idPedido, String origem, String destino, String tipoCarga, double pesoKg) {
        this.idPedido = idPedido;
        this.origem = origem;
        this.destino = destino;
        this.tipoCarga = tipoCarga;
        this.pesoKg = pesoKg;
    }

    public String getIdPedido() {
        return idPedido;
    }

    public String getOrigem() {
        return origem;
    }

    public String getDestino() {
        return destino;
    }

    public String getTipoCarga() {
        return tipoCarga;
    }

    public double getPesoKg() {
        return pesoKg;
    }
}