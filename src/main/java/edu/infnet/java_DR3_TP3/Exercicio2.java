package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio2 {

    public static void main(String[] args) throws Exception {
        int[] ids = {1, 2, 3, 4, 5, 6, 7, 8};

        for (int id : ids) {
            HttpURLConnection conexao = (HttpURLConnection) URI.create(
                    "https://apichallenges.eviltester.com/sim/entities/" + id).toURL().openConnection();
            conexao.setRequestMethod("GET");

            int codigoStatus = conexao.getResponseCode();
            System.out.println("Entidade ID " + id + " - Código de status: " + codigoStatus);
            System.out.println("Resposta: " + HttpUtil.lerResposta(conexao));
            System.out.println("---");
            conexao.disconnect();
        }
    }
}
