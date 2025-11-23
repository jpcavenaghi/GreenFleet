package com.greenfleet.logistica;

import com.greenfleet.logistica.adapters.GoogleMapsAdapter;
import com.greenfleet.logistica.adapters.IServicoDeMapas;
import com.greenfleet.logistica.adapters.WazeAdapter;
import com.greenfleet.logistica.modelo.Pedido;
import com.greenfleet.logistica.processamento.EntregaComumProcessador;
import com.greenfleet.logistica.processamento.EntregaRefrigeradaProcessador;
import com.greenfleet.logistica.processamento.ProcessadorDeEntrega;
import com.greenfleet.logistica.validacao.IValidadorHandler;
import com.greenfleet.logistica.validacao.ValidarDisponibilidadeVeiculoHandler;
import com.greenfleet.logistica.validacao.ValidarEnderecoHandler;
import com.greenfleet.logistica.validacao.ValidarRestricaoDeCargaHandler;

import java.util.Scanner;
public class App {

    public static void pausar() {
        try {
            Thread.sleep(1500); 
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        // CONFIGURAÇÃO DOS PADRÕES
        
        // Padrão Chain of Responsibility (Montagem da Cadeia)
        IValidadorHandler handlerEndereco = new ValidarEnderecoHandler();
        IValidadorHandler handlerDisponibilidade = new ValidarDisponibilidadeVeiculoHandler();
        IValidadorHandler handlerRestricao = new ValidarRestricaoDeCargaHandler();
        
        handlerEndereco.setProximo(handlerDisponibilidade);
        handlerDisponibilidade.setProximo(handlerRestricao);
        
        System.out.println("========================================================================");
        System.out.println("             BEM-VINDO AO SISTEMA GREENFLEET DE LOGÍSTICA");
        System.out.println("========================================================================");
        pausar();

        // ESCOLHA DO ADAPTER 
        System.out.println("\n------------------------------------------------------------------------");
        System.out.println("PASSO 1: CONFIGURAÇÃO DO SERVIÇO DE MAPAS (Padrão Adapter)");
        pausar();
        System.out.println("Escolha a API de transporte para obter os dados brutos:");
        System.out.println(" [1] - Google Maps Adapter");
        System.out.println(" [2] - Waze Adapter");
        pausar();
        System.out.print("Escolha a API (1 ou 2): ");
        String escolhaApi = scanner.nextLine();

        IServicoDeMapas servicoMapas; 
        if (escolhaApi.equals("2")) {
            servicoMapas = new WazeAdapter();
            System.out.println("-> Adaptador configurado: Waze API.");
        } else {
            servicoMapas = new GoogleMapsAdapter();
            System.out.println("-> Adaptador configurado: Google Maps API.");
        }
        pausar();

        // ESCOLHA DO TEMPLATE METHOD E CRIAÇÃO DO PEDIDO ---
        
        System.out.println("\n------------------------------------------------------------------------");
        System.out.println("PASSO 2: ESCOLHA DO TIPO DE ENTREGA (Define o Template Method e Strategy)");
        pausar();
        System.out.println("Tipos de Entrega disponíveis:");
        System.out.println(" [1] - Comum (Strategy: Rota Mais Rápida)");
        System.out.println(" [2] - Refrigerada (Strategy: Rota Menor CO2)");
        pausar();
        System.out.print("Escolha o tipo de entrega (1 ou 2): ");
        String escolhaEntrega = scanner.nextLine();
        
        String tipoCarga = (escolhaEntrega.equals("2")) ? "REFRIGERADA" : "COMUM";
        double peso = (escolhaEntrega.equals("2")) ? 450.0 : 50.0; 
        
        Pedido pedido = new Pedido("P-" + System.currentTimeMillis(), "Rua do Cliente", "Centro Logístico", tipoCarga, peso);
        
        System.out.println("\n-> PEDIDO CRIADO: ID: " + pedido.getIdPedido() + " | Tipo: " + tipoCarga + " | Peso: " + peso + " kg");
        pausar();
        
        // A. Inicia a Cadeia de Responsabilidade
        System.out.println("\n------------------------------------------------------------------------");
        System.out.println("PASSO 3: INICIANDO VALIDAÇÃO (CHAIN OF RESPONSIBILITY)");
        pausar();
        boolean aprovado = handlerEndereco.validar(pedido);
        pausar();
        
        if (aprovado) {
            // B. Seleciona o Processador (Template Method)
            System.out.println("\n------------------------------------------------------------------------");
            System.out.println("PASSO 4: EXECUTANDO O PROCESSO (TEMPLATE METHOD & STRATEGY)");
            pausar();
            
            ProcessadorDeEntrega processador;
            
            if (tipoCarga.equals("REFRIGERADA")) {
                processador = new EntregaRefrigeradaProcessador(pedido, servicoMapas);
            } else {
                processador = new EntregaComumProcessador(pedido, servicoMapas);
            }
            
            processador.processar();
            pausar();
            
        } else {
            System.out.println("\n--- Processamento abortado devido a falha na validação! ---");
        }
        
        scanner.close();
        System.out.println("\n========================================================================");
    }
}