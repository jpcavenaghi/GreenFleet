package com.greenfleet.logistica.validacao;

import com.greenfleet.logistica.App;
import com.greenfleet.logistica.modelo.Pedido;

public abstract class ValidadorBase implements IValidadorHandler {

    private IValidadorHandler proximo; 

    @Override
    public void setProximo(IValidadorHandler proximo) {
        this.proximo = proximo;
    }

    protected boolean passarAdiante(Pedido pedido) {
        if (this.proximo == null) {
            System.out.println("  [Chain] -> Validação completa. Pedido APROVADO.");
            App.pausar();
            return true;
        }
        return proximo.validar(pedido);
    }
}