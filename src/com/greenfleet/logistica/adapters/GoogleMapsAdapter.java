package com.greenfleet.logistica.adapters;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.DadosDeRota;

public class GoogleMapsAdapter implements IServicoDeMapas {

    private ApiGoogleMaps apiGoogle = new ApiGoogleMaps();

    @Override
    public DadosDeRota obterRota(String origem, String destino) {
        System.out.println("   [Adapter] Adaptando chamada para ApiGoogleMaps...");
        App.pausar();
        String dadosBrutos = apiGoogle.getDirections(origem, destino);
        
        return new DadosDeRota(
            20.0,  // Distância simulada
            35.0,  // Tempo simulado
            3.5,   // CO2 simulado
            dadosBrutos,
            "Google Maps"
        );
    }

    private static class ApiGoogleMaps {
        public String getDirections(String start, String end) {
            return "JSON_GOOGLE_ROTA_RAPIDA_(" + start + "->" + end + ")";
        }
    }
}