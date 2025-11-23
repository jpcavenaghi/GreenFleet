package com.greenfleet.logistica.rota;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.DadosDeRota;
import com.greenfleet.logistica.modelo.Rota;

public class RotaMaisRapidaStrategy implements IEstrategiaDeRota {

    @Override
    public Rota calcular(DadosDeRota dadosRota, String idPedido) {
        System.out.println("      [Strategy] -> Aplicando RotaMaisRapidaStrategy.");
        App.pausar();

        // Simulação de criação da Rota final
        return new Rota(
            "RAPIDA-" + idPedido,
            dadosRota.getDistanciaKm(),     
            dadosRota.getTempoMin() * 0.95,    
            dadosRota.getCo2Estimado() * 1.15, 
            "Mais Rápida"
        );
    }
}