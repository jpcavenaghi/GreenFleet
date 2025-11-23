package com.greenfleet.logistica.validacao;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.Pedido;

public class ValidarEnderecoHandler extends ValidadorBase {

    @Override
    public boolean validar(Pedido pedido) {
        System.out.println("[Chain] Executando ValidarEnderecoHandler...");
        App.pausar();
        
        // Verifica se os endereços são minimamente válidos
        if (pedido.getOrigem() == null || pedido.getDestino() == null || pedido.getOrigem().isEmpty()) {
            System.out.println("  [Chain] Falha: Endereço de origem inválido.");
            App.pausar();
            return false;
        }
        
        // Se aprovado, chama o próximo elo da cadeia
        return passarAdiante(pedido);
    }
}