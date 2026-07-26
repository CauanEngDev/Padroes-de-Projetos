package subsistema2.cep;

import com.cauandev.Singleton.SingletonEager;

public class CepAPI {
    private static CepAPI instancia = new CepAPI();

    private CepAPI() { super(); }

    public static CepAPI getInstance() {
        return instancia;
    }

    public String recuperarCidade(String cep) {
        return "Xique-Xique";
    }

    public String recuperarEstado(String cep) {
        return "BA";
    }
}
