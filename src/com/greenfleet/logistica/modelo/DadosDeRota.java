package com.greenfleet.logistica.modelo;

public class DadosDeRota {
    
    private final double distanciaKm;
    private final double tempoMin;
    private final double co2Estimado;
    
    private final String dadosBrutosApi;
    private final String fonteApi; 

    public DadosDeRota(double distanciaKm, double tempoMin, double co2Estimado, String dadosBrutosApi, String fonteApi) {
        this.distanciaKm = distanciaKm;
        this.tempoMin = tempoMin;
        this.co2Estimado = co2Estimado;
        this.dadosBrutosApi = dadosBrutosApi;
        this.fonteApi = fonteApi;
    }

    // Getters para as métricas
    public double getDistanciaKm() {
        return distanciaKm;
    }

    public double getTempoMin() {
        return tempoMin;
    }

    public double getCo2Estimado() {
        return co2Estimado;
    }

    public String getFonteApi() {
        return fonteApi;
    }
}