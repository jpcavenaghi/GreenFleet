package com.greenfleet.logistica.processamento;

import com.greenfleet.logistica.adapters.IServicoDeMapas;
import com.greenfleet.logistica.modelo.Pedido;
import com.greenfleet.logistica.rota.IEstrategiaDeRota;
import com.greenfleet.logistica.rota.RotaMaisRapidaStrategy;

public class EntregaComumProcessador extends ProcessadorDeEntrega {

    public EntregaComumProcessador(Pedido pedido, IServicoDeMapas servicoMapas) {
        super(pedido, servicoMapas);
    }

    @Override
    protected boolean validarVeiculo() {
        System.out.println("  [Template Hook] Validando: Requer veículo padrão (moto ou carro).");
        // Qualquer tipo de carga é aceito, desde que não seja refrigerada.
        if (!pedido.getTipoCarga().equals("REFRIGERADA")) {
            return true;
        }
        return false;
    }

    @Override
    protected IEstrategiaDeRota definirEstrategiaDeRota() {
        System.out.println("  [Template Hook] Definindo Estratégia: Usando RotaMaisRapidaStrategy.");
        return new RotaMaisRapidaStrategy(); 
    }
}