package com.greenfleet.logistica.rota;

import com.greenfleet.logistica.modelo.DadosDeRota;
import com.greenfleet.logistica.modelo.Rota;

public interface IEstrategiaDeRota {
    Rota calcular(DadosDeRota dadosRota, String idPedido);
}