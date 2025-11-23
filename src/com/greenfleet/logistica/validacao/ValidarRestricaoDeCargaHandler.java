package com.greenfleet.logistica.validacao;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.Pedido;

public class ValidarRestricaoDeCargaHandler extends ValidadorBase {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[Chain] Executando ValidarRestricaoDeCargaHandler...");
        App.pausar();
        
        // Cargas com peso extremo são sempre rejeitadas.
        if (pedido.getPesoKg() > 2000) {
            System.out.println("  [Chain] Falha: Pedido rejeitado por limite de peso (carga > 2000kg).");
            App.pausar();
            return false;
        }
        
        // Se aprovado, chama o próximo elo da cadeia(encerra)
        return passarAdiante(pedido);
    }
}