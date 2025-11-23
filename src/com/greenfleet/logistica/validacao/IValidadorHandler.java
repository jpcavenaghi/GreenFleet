package com.greenfleet.logistica.validacao;

import com.greenfleet.logistica.modelo.Pedido;

public interface IValidadorHandler {

    void setProximo(IValidadorHandler proximo);

    boolean validar(Pedido pedido);
}