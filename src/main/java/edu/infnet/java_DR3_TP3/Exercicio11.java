package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio11 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities").toURL().openConnection();
        conexao.setRequestMethod("OPTIONS");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("OPTIONS - Código de status: " + codigoStatus);

        String metodosPermitidos = conexao.getHeaderField("Allow");
        System.out.println("Métodos permitidos (Allow): " + metodosPermitidos);

        conexao.disconnect();
    }
}
