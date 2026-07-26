package com.cauandev.Facade;

import subsistema1.crm.CrmService;
import subsistema2.cep.CepAPI;

public class Facade {
    public void migrarCliente(String name, String cep) {
        String cidade = CepAPI.getInstance().recuperarCidade(cep);
        String estado = CepAPI.getInstance().recuperarEstado(cep);

        CrmService.gravarCliente(name, cep, cidade, estado);
    }
}
