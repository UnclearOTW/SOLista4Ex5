package view;

import java.io.BufferedReader;
import java.io.InputStreamReader;

public class ThreadPing extends Thread {
    private String servidor;
    private String nome;

    public ThreadPing(String servidor, String nome) {
        this.servidor = servidor;
        this.nome = nome;
    }

    @Override
    public void run() {
        String os = System.getProperty("os.name");
        if (!os.contains("Linux")) {
            System.out.println("Sistema operacional não suportado para ping.");
            return;
        }

        try {
            Process processo = Runtime.getRuntime().exec("ping -4 -c 10 " + servidor);
            BufferedReader reader = new BufferedReader(new InputStreamReader(processo.getInputStream()));

            String linha;
            double soma = 0;
            int cont = 0;

            while ((linha = reader.readLine()) != null) {
                if (linha.contains("time=")) {
                    String[] partes = linha.split("time=");
                    String tempoStr = partes[1].split(" ")[0];
                    double tempo = Double.parseDouble(tempoStr);
                    soma += tempo;
                    cont++;

                    System.out.println(nome + " - Iteração " + cont + " - Tempo: " + tempo + " ms");
                }
            }

            if (cont > 0) {
                double media = soma / cont;
                System.out.println(nome + " - Tempo médio: " + media + " ms");
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

