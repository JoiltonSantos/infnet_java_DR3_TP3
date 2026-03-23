package edu.infnet.java_DR3_TP3;

import java.net.HttpURLConnection;
import java.net.URI;

public class Exercicio9 {

    public static void main(String[] args) throws Exception {
        HttpURLConnection conexaoDelete = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/9").toURL().openConnection();
        conexaoDelete.setRequestMethod("DELETE");

        int codigoStatusDelete = conexaoDelete.getResponseCode();
        System.out.println("DELETE - Código de status: " + codigoStatusDelete);
        conexaoDelete.disconnect();

        HttpURLConnection conexaoGet = (HttpURLConnection) URI.create(
                "https://apichallenges.eviltester.com/sim/entities/9").toURL().openConnection();
        conexaoGet.setRequestMethod("GET");

        int codigoStatusGet = conexaoGet.getResponseCode();
        System.out.println("GET após DELETE - Código de status: " + codigoStatusGet);

        if (codigoStatusGet == 404) {
            System.out.println("Entidade 9 não encontrada após exclusão (404).");
        }

        System.out.println("GET - Resposta: " + HttpUtil.lerErro(conexaoGet));
        conexaoGet.disconnect();
    }
}
