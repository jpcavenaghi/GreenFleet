package com.greenfleet.logistica.processamento;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.adapters.IServicoDeMapas;
import com.greenfleet.logistica.modelo.Pedido;
import com.greenfleet.logistica.rota.CalculadorDeRota;
import com.greenfleet.logistica.rota.IEstrategiaDeRota;

public abstract class ProcessadorDeEntrega {

    protected Pedido pedido;
    protected CalculadorDeRota calculadorDeRota;

    public ProcessadorDeEntrega(Pedido pedido, IServicoDeMapas servicoMapas) {
        this.pedido = pedido;
        this.calculadorDeRota = new CalculadorDeRota(servicoMapas);
    }

    public final void processar() {
        System.out.println("\n[Template] --- Iniciando Processamento de Entrega ---");
        App.pausar();
        
        carregarDadosDoPedido();
        
        if (validarVeiculo()) { 
            IEstrategiaDeRota estrategia = definirEstrategiaDeRota();
            calcularRota(estrategia);
        } else {
            System.out.println("[Template] Falha: Não foi possível validar o veículo necessário.");
            App.pausar();
        }
        
        designarEntregador();
        
        System.out.println("[Template] --- Processamento Finalizado ---");
    }

    // Métodos Concretos (Fixos)
    private void carregarDadosDoPedido() {
        System.out.println("[Template] Carregando dados do Pedido ID: " + pedido.getIdPedido());
        App.pausar();
    }

    private void designarEntregador() {
        System.out.println("[Template] Notificando e designando entregador para a rota.");
        App.pausar();
    }
    
    private void calcularRota(IEstrategiaDeRota estrategia) {
        calculadorDeRota.setEstrategia(estrategia);
        calculadorDeRota.executarCalculo(
            pedido.getOrigem(), 
            pedido.getDestino(), 
            pedido.getIdPedido()
        );
    }

    protected abstract boolean validarVeiculo();
    
    protected abstract IEstrategiaDeRota definirEstrategiaDeRota();
}