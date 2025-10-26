import java.net.*;
import java.util.Scanner;

public class ClienteUDP {
    public static void main(String[] args) {
        String hostname = "localhost";
        int port = 12345;

        try (DatagramSocket socket = new DatagramSocket()) {
            InetAddress address = InetAddress.getByName(hostname);
            Scanner sc = new Scanner(System.in);

            System.out.println("Cliente UDP iniciado. Digite mensagens para enviar ao servidor.");
            System.out.println("Digite uma mensagem ao serve ou'sair' para encerrar.");

            while (true) {
                System.out.print("> ");
                String message = sc.nextLine();
                byte[] buffer = message.getBytes();

                DatagramPacket packet = new DatagramPacket(buffer, buffer.length, address, port);
                socket.send(packet);

                if (message.equalsIgnoreCase("sair")) {
                    System.out.println("Encerrando cliente UDP...");
                    break;
                }

                byte[] responseBuffer = new byte[1024];
                DatagramPacket responsePacket = new DatagramPacket(responseBuffer, responseBuffer.length);
                socket.receive(responsePacket);

                String response = new String(responsePacket.getData(), 0, responsePacket.getLength());
                System.out.println("Resposta do servidor: " + response);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
