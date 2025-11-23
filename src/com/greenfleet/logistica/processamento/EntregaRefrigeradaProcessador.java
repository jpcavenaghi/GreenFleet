package com.greenfleet.logistica.processamento;

import com.greenfleet.logistica.adapters.IServicoDeMapas;
import com.greenfleet.logistica.modelo.Pedido;
import com.greenfleet.logistica.rota.IEstrategiaDeRota;
import com.greenfleet.logistica.rota.RotaMenorCO2Strategy;
import com.greenfleet.logistica.App;

public class EntregaRefrigeradaProcessador extends ProcessadorDeEntrega {

    public EntregaRefrigeradaProcessador(Pedido pedido, IServicoDeMapas servicoMapas) {
        super(pedido, servicoMapas);
    }

    @Override
    protected boolean validarVeiculo() {
        System.out.println("  [Template Hook] Validando: Requer veículo com refrigeração.");
        // Apenas aceitamos se o tipo de carga for refrigerada e o peso for baixo.
        if (pedido.getTipoCarga().equals("REFRIGERADA")) {
            System.out.println("  [Template Hook] Sucesso: Veículo refrigerado encontrado.");
            App.pausar();
            return true;
        }
        System.out.println("  [Template Hook] Falha: Veículo refrigerado não disponível para esta carga.");
        App.pausar();
        return false;
    }

    @Override
    protected IEstrategiaDeRota definirEstrategiaDeRota() {
        System.out.println("  [Template Hook] Definindo Estratégia: Obrigatório RotaMenorCO2Strategy.");
        App.pausar();
        return new RotaMenorCO2Strategy();
    }
}