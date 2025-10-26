import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Cliente {
    public static void main(String[] args) {
        String hostname = "localhost";
        String message = "01, servidor";
        int port = 12345;

        Scanner sc = new Scanner(System.in);

        try (Socket socket = new Socket(hostname, port)) {
            PrintWriter writer = new PrintWriter(socket.getOutputStream(), true);
            BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));

            while (true) {

                writer.println(message);


                String serverResponse = reader.readLine();


                if (serverResponse == null) {
                    System.out.println("Servidor encerrou a conexão.");
                    break;
                }

                System.out.println("Digite 'sair' paras encerrar a comunicacao.");
                String userInput = sc.nextLine();

                if (userInput.equalsIgnoreCase("sair")) {
                    writer.println("sair");
                    System.out.println("Aguardando o servidor encerrar a conexão...");

                    while ((serverResponse = reader.readLine()) != null) {
                        System.out.println("Servidor: " + serverResponse);
                    }
                    System.out.println("Conexão finalizada pelo servidor.");
                    break;
                }
            }

        } catch (UnknownHostException ex) {
            System.out.println("Servidor não encontrado: " + ex.getMessage());
        } catch (IOException ex) {
            System.out.println("Erro de I/O: " + ex.getMessage());
        }
    }
}
