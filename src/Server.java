import java.io.*;
import java.net.*;


public class Server {
    public static void main(String[] args){
        int port = 12345;
        String clientMessage;

        try(ServerSocket serverSocket = new ServerSocket(port)){
          System.out.println("Servidor iniciado e aguardando conexao na porta " + port);

          while (true) {
              Socket clientSocket = serverSocket.accept();
              System.out.println("Conexao estabelecida com cliente " + clientSocket.getInputStream());

              InputStream input = clientSocket.getInputStream();
              BufferedReader reader = new BufferedReader(new InputStreamReader(input));

              OutputStream output = clientSocket.getOutputStream();
              PrintWriter writer = new PrintWriter(output, true);

              while ((clientMessage = reader.readLine()) != null) {
                  System.out.println("Mensagem recebida do cliente: " + clientMessage);

                  if (clientMessage.equalsIgnoreCase("sair")) {
                      writer.println("Conexao encerrada pelo cliente.");
                      break;
                  }

                  writer.println("Servidor recebeu: " + clientMessage);
              }

              System.out.println("Cliente desconectado.");
              clientSocket.close();
          }
        }catch (IOException ex){
            ex.printStackTrace();
        }
    }
}
