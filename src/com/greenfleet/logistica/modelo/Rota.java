package com.greenfleet.logistica.modelo;

public class Rota {

    private final String idRota;
    private final double distanciaKm;
    private final double tempoEstimadoMin;
    private final double emissaoCO2Estimada;
    private final String descricaoEstrategia; 

    // Construtor
    public Rota(String idRota, double distanciaKm, double tempoEstimadoMin, double emissaoCO2Estimada, String descricaoEstrategia) {
        this.idRota = idRota;
        this.distanciaKm = distanciaKm;
        this.tempoEstimadoMin = tempoEstimadoMin;
        this.emissaoCO2Estimada = emissaoCO2Estimada;
        this.descricaoEstrategia = descricaoEstrategia;
    }

    public double getEmissaoCO2Estimada() {
        return emissaoCO2Estimada;
    }
    
    public double getDistanciaKm() {
        return distanciaKm;
    }
    

    @Override
    public String toString() {
        return String.format("Rota %s: Distância=%.2f km, Tempo=%d min, CO2=%.2f kg (%s)",
                             idRota, distanciaKm, (int)tempoEstimadoMin, emissaoCO2Estimada, descricaoEstrategia);
    }
}