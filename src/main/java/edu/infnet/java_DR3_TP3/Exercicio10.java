package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio10 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexao = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/2").toURL().openConnection();
        conexao.setRequestMethod("DELETE");

        int codigoStatus = conexao.getResponseCode();
        System.out.println("DELETE - Código de status: " + codigoStatus);

        if (codigoStatus == 403) {
            System.out.println("Exclusão proibida (403).");
        } else if (codigoStatus == 405) {
            System.out.println("Método não permitido para esta entidade (405).");
        }

        System.out.println("Resposta: " + HttpUtil.lerErro(conexao));
        conexao.disconnect();
    }
}
