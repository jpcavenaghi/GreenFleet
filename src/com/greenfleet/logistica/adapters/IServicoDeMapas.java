package com.greenfleet.logistica.adapters;

import com.greenfleet.logistica.modelo.Pedido;
import com.greenfleet.logistica.modelo.DadosDeRota; 

public interface IServicoDeMapas {
    DadosDeRota obterRota(String origem, String destino);
}