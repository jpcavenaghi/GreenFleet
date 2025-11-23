package com.greenfleet.logistica.validacao;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.Pedido;

public class ValidarDisponibilidadeVeiculoHandler extends ValidadorBase {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[Chain] Executando ValidarDisponibilidadeVeiculoHandler...");

        //Cargas refrigeradas só são aceitas se houver disponibilidade
        if (pedido.getTipoCarga().equals("REFRIGERADA") && pedido.getPesoKg() > 500) {
            System.out.println("  [Chain] Falha: Carga refrigerada excede o limite de peso disponível (500kg).");
            App.pausar();
            return false;
        }
        
        // Se aprovado, chama o próximo elo da cadeia
        return passarAdiante(pedido);
    }
}