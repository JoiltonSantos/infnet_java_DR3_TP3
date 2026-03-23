package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio4 {

    public static void main(String[] args) throws Exception {
        String urlFinal = "https://apichallenges.eviltester.com/sim/entities?categoria=teste&limite=5";
        System.out.println("URL montada: " + urlFinal);

        HttpURLConnection conexao = (HttpURLConnection) URI.create(urlFinal).toURL().openConnection();
        conexao.setRequestMethod("GET");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("Código de status: " + codigoStatus);
        System.out.println("Resposta: " + HttpUtil.lerResposta(conexao));
        conexao.disconnect();
    }
}
