package edu.infnet.java_DR3_TP3;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;

class HttpUtil {

    static String lerResposta(HttpURLConnection conexao) throws Exception {
        return lerStream(conexao.getInputStream());
    }

    static String lerErro(HttpURLConnection conexao) throws Exception {
        return lerStream(conexao.getErrorStream());
    }

    private static String lerStream(java.io.InputStream stream) throws Exception {
        BufferedReader leitor = new BufferedReader(new InputStreamReader(stream));
        StringBuilder resposta = new StringBuilder();
        String linha;
        while ((linha = leitor.readLine()) != null) {
            resposta.append(linha);
        }
        leitor.close();
        return resposta.toString();
    }

    static void enviarJson(HttpURLConnection conexao, String corpo) throws Exception {
        conexao.setRequestProperty("Content-Type", "application/json");
        conexao.setDoOutput(true);
        DataOutputStream saida = new DataOutputStream(conexao.getOutputStream());
        saida.writeBytes(corpo);
        saida.flush();
        saida.close();
    }
}
