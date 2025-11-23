package com.greenfleet.logistica.rota;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.DadosDeRota;
import com.greenfleet.logistica.modelo.Rota;

/**
 * Estratégia Concreta: Prioriza a rota com a menor emissão de CO2.
 */
public class RotaMenorCO2Strategy implements IEstrategiaDeRota {

    @Override
    public Rota calcular(DadosDeRota dadosRota, String idPedido) {
        System.out.println("      [Strategy] -> Aplicando RotaMenorCO2Strategy.");
        App.pausar();

        // Simulação de criação da Rota final
        return new Rota(
            "CO2-" + idPedido, 
            dadosRota.getDistanciaKm() * 1.05, 
            dadosRota.getTempoMin() * 1.10, 
            dadosRota.getCo2Estimado() * 0.80, // CO2 reduzido 
            "Menor Emissão de CO2"
        );
    }
}