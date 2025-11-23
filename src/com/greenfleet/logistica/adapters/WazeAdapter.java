package com.greenfleet.logistica.adapters;

import com.greenfleet.logistica.modelo.DadosDeRota;
import static com.greenfleet.logistica.App.pausar;

public class WazeAdapter implements IServicoDeMapas {
    private ApiWaze apiWaze = new ApiWaze();

    @Override
    public DadosDeRota obterRota(String origem, String destino) {
        System.out.println("   [Adapter] Adaptando chamada para ApiWaze...");
        pausar();

        String dadosBrutos = apiWaze.findRoute(origem, destino, "FASTEST");
        
        return new DadosDeRota(
            18.5,  // Distância simulada para Waze (ligeiramente menor)
            30.0,  // Tempo simulado (ligeiramente mais rápido)
            4.0,   // CO2 simulado (pode ser maior, pois o Waze foca em velocidade)
            dadosBrutos,
            "Waze API"
        );
    }

    private static class ApiWaze {
        public String findRoute(String start, String end, String criteria) {
            return "JSON_WAZE_RUTA_(" + criteria + ")_(" + start + "->" + end + ")";
        }
    }
}