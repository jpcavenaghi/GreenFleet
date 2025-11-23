package com.greenfleet.logistica.rota;

import com.greenfleet.logistica.adapters.IServicoDeMapas;
import com.greenfleet.logistica.modelo.DadosDeRota;
import com.greenfleet.logistica.modelo.Rota;

public class CalculadorDeRota {

    private final IServicoDeMapas servicoMapas; // Referência Adapter
    private IEstrategiaDeRota estrategia;        // Referência Strategy

    public CalculadorDeRota(IServicoDeMapas servicoMapas) {
        this.servicoMapas = servicoMapas;
    }

    public void setEstrategia(IEstrategiaDeRota estrategia) {
        this.estrategia = estrategia;
    }

    public Rota executarCalculo(String origem, String destino, String idPedido) {
        if (estrategia == null) {
            throw new IllegalStateException("Nenhuma estratégia de rota foi definida.");
        }
        
        // Usa o Adapter para obter os dados brutos da API
        System.out.println("   [Contexto] -> Obtendo dados de mapa via Adapter...");
        DadosDeRota dadosBrutos = servicoMapas.obterRota(origem, destino);
        
        return estrategia.calcular(dadosBrutos, idPedido);
    }
}